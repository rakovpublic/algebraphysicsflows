"""Independent fixed rank-five P7 graph/minor and split-unit-incidence verification.
No ideal solving, saturation algorithm or Java verdict oracle.
"""
import itertools
from check_p7_matrices101 import Span, flat

PAIRS = list(itertools.combinations(range(5), 2))


def verify_graph(K, native_map, graph, check):
    check(graph['field_generators_squared'] == [str(x) for x in K.rad], 'graph actual coefficient field')
    check(K.mat(graph['linear_map']) == native_map and len(native_map) == 5 and K.rank(native_map) == 5, 'graph actual invertible map')
    W = [[K.sub(K.mul(native_map[i][a], native_map[j][b]), K.mul(native_map[i][b], native_map[j][a])) for a, b in PAIRS] for i, j in PAIRS]
    check(K.mat(graph['exterior_square']) == W, 'graph independent exterior minors')
    check(graph['variables'] == [prefix + str(i) + str(j) for prefix in ('p', 'q') for i, j in PAIRS] + ['z'], 'distinct source,target,scale variables')
    check(graph['open_conditions'] == ['p != 0', 'q != 0', 'z != 0'] and graph['native_base_ideals_required'] is True, 'graph nonzero projective/unit scope')

    def polynomial(terms):
        result = {}
        for ex, value in terms:
            ex = tuple(ex)
            check(len(ex) == 21 and all(type(x) is int and x >= 0 for x in ex) and sum(ex) in (1, 2), 'graph monomial domain')
            co = K.read(value)
            check(co != K.z and ex not in result, 'graph sparse nonzero unique terms')
            result[ex] = co
        return result

    actual = [polynomial(terms) for terms in graph['graph_ideal_generators']]
    expected = []
    for i in range(10):
        ex = [0] * 21
        ex[10 + i] = 1
        terms = {tuple(ex): K.o}
        for j in range(10):
            if W[i][j] != K.z:
                ex = [0] * 21
                ex[j] = ex[20] = 1
                terms[tuple(ex)] = K.neg(W[i][j])
        expected.append(terms)
    check(actual == expected, 'every graph coefficient q minus z times exterior action')
    actual = [polynomial(terms) for terms in graph['plucker_ideal_generators']]
    expected = []
    for offset in (0, 10):
        for a, b, c, d in itertools.combinations(range(5), 4):
            terms = {}
            for u, v, sign in [((a, b), (c, d), 1), ((a, c), (b, d), -1), ((a, d), (b, c), 1)]:
                ex = [0] * 21
                ex[offset + PAIRS.index(u)] += 1
                ex[offset + PAIRS.index(v)] += 1
                terms[tuple(ex)] = K.scale(K.o, sign)
            expected.append(terms)
    normalize = lambda polys: {tuple(sorted(poly.items())) for poly in polys}
    check(len(actual) == 10 and normalize(actual) == normalize(expected), 'source and target Plucker equations without conflation')


def verify_unit_incidence(K, native_component, native_cycles, hom_dimension, geometry, check):
    """Reconstruct splitting hypotheses from raw matrices before applying the proved bundle theorem."""
    check(geometry['scheme']=='{(X,P): X in End_A(V)^units, P in Inv_2(A), X(P)=P}; projective P and det(X)!=0','exact unit/projective incidence scheme,not affine closure')
    I = K.eye(5)
    zero = [[K.z] * 5 for _ in range(5)]
    generated, span = [I], Span(K)
    span.add(flat(I))
    cursor = 0
    while cursor < len(generated):
        for h in native_cycles:
            value = K.mm(h, generated[cursor])
            if span.add(flat(value)):
                generated.append(value)
        cursor += 1
    G = K.mat(native_component['gram'])
    Gi = K.mi(G)
    star = lambda x: K.mm(Gi, K.mm(K.adj(x), G))
    check(K.adj(G) == G and all(K.mm(star(h), h) == I for h in native_cycles), 'actual native Hermitian-unitary cycles')
    check(all(span.has(flat(star(a))) for a in generated), 'generated algebra really star closed')
    blocks, types = [], []
    for raw in native_component['central_blocks']:
        n, m = raw['n'], raw['m']
        check(type(n) is int and type(m) is int and n >= 1 and m >= 1 and (n == 1 or m == 1), 'actual absolute split block profile')
        check(raw['quadratic'] is False and K.mat(raw['e1']) == zero, 'no discarded nonsplit field component')
        e = K.mat(raw['e0'])
        check(K.mm(e, e) == e and star(e) == e and span.has(flat(e)), 'raw central self-adjoint idempotent in actual algebra')
        check(all(K.mm(e, h) == K.mm(h, e) for h in native_cycles) and K.rank(e) == n * m, 'actual central block rank')
        Ae = Span(K)
        for a in generated:
            Ae.add(flat(K.mm(a, e)))
        check(len(Ae) == n * n, 'scalar or full matrix block certified from raw generated algebra')
        for f in blocks:
            check(K.mm(e, f) == zero and K.mm(f, e) == zero, 'orthogonal raw splitting blocks')
        blocks.append(e)
        types.append((n, m))
    total = zero
    for e in blocks:
        total = K.ma(total, e)
    D = sum(m * m for n, m in types)
    check(total == I and sum(n * m for n, m in types) == 5 and sum(n * n for n, m in types) == len(span), 'complete actual split representation')
    check(D == hom_dimension == geometry['commutant_dimension'], 'complete independently solved commutant agrees with splitting')
    check(geometry['preconditions_certified'] is True and geometry['native_block_types'] == [list(t) for t in types], 'reported theorem hypotheses match raw proof')
    for key in ('expanded_saturation_basis_computed', 'full_affine_singular_locus_classified', 'cross_fibre_transporter_chosen', 'native_physical_selector_derived'):
        check(geometry[key] is False, 'unit-open scope not promoted: ' + key)
    expected = {tuple(v): sum(d * (m - d) for (n, m), d in zip(types, v)) for v in itertools.product(*(range(m + 1) for n, m in types)) if sum(n * d for (n, m), d in zip(types, v)) == 2}
    observed = {}
    for comp in geometry['components']:
        v = tuple(comp['dimension_vector'])
        check(v in expected and v not in observed, 'one unit-incidence component per actual rank vector')
        base = expected[v]
        check(comp['grassmann_base_dimension'] == base and comp['parabolic_fibre_dimension'] == D - base and comp['incidence_dimension'] == D, 'Grassmann/parabolic dimension formula')
        check(comp['geometrically_irreducible'] is True and comp['smooth_on_declared_open'] is True, 'proved associated-parabolic-bundle conclusions')
        check(comp['point_status'] == 'EXACT_FIELD_POINT', 'native split-profile point actually exported')
        B = [[K.read(x) for x in row] for row in comp['plane_basis']]
        check(len(B) == 2 and all(len(row) == 5 for row in B) and K.rank(B) == 2, 'unit-incidence sample plane exact rank')
        BS = Span(K)
        for row in B:
            BS.add(row)
        check(all(BS.has(K.mv(h, row)) for h in native_cycles for row in B), 'unit-incidence sample invariant under actual cycles')
        check(K.mat(comp['unit_witness']) == I, 'unit-incidence identity unit actually fixes sample')
        for (n, m), e, d in zip(types, blocks, v):
            check(K.rank([K.mv(e, row) for row in B]) == n * d, 'sample belongs to addressed rank-vector component')
        observed[v] = base
    check(observed == expected, 'all and only actual unit-incidence components classified')
    check(geometry['status'] == ('UNIT_INCIDENCE_COMPONENTS_CLASSIFIED' if expected else 'EMPTY_BECAUSE_NATIVE_INV2_EMPTY'), 'empty unit incidence iff actual invariant-plane base empty')
    return {'component_count': len(expected), 'component_dimension': D if expected else None, 'scope': 'split semisimple unit/projective incidence;not full affine closure or saturation basis'}


def verify_relative_graph_geometry(K,c,H,dimension,geometry,check,expected_map=None,target_cycles=None,unit_witness=None,source_projectors=None):
    """Apply the product/graph theorem after verify_unit_incidence proved this actual split source."""
    variable=expected_map is None;X=(K.eye(5) if unit_witness is None else unit_witness) if variable else expected_map;target_cycles=H if target_cycles is None else target_cycles
    types=[(b['n'],b['m']) for b in c['central_blocks']]
    check(all((n==1 or m==1) and not b['quadratic'] for (n,m),b in zip(types,c['central_blocks'])) and sum(n*m for n,m in types)==5 and (not variable or dimension==sum(m*m for n,m in types)),'actual absolute split profile and unit torsor dimension,not generic field splitting')
    projectors=[K.mat(b['e0']) for b in c['central_blocks']] if source_projectors is None else source_projectors;check(len(projectors)==len(types),'all actual source central projectors after any declared field embedding')
    check(geometry['preconditions_certified'] is True and geometry['field_generators_squared']==[str(x) for x in K.rad] and geometry['native_block_types']==[list(t) for t in types],'relative graph uses the independently certified actual source splitting')
    check(geometry['scheme']==('UNIT_GRAPH_ISOMORPHIC_TO_UNIT_HOM_TIMES_SOURCE_INV2' if variable else 'FIXED_GRAPH_ISOMORPHIC_TO_SOURCE_INV2') and geometry['unit_parameter_dimension']==dimension,'relative unit graph distinguished from fixed-plane stabilizer incidence')
    check(geometry['projection']=='(X,P,Q) maps to (X,P); inverse Q=X(P); fixed-map case omits X','explicit product isomorphism,not dimension guessing')
    for flag in ['nonunit_maps_are_global_grassmann_transporters','affine_singular_incidence_classified','native_physical_connection_derived']:check(geometry[flag] is False,'relative graph scope firewall: '+flag)
    expected={tuple(v):sum(d*(m-d) for (n,m),d in zip(types,v)) for v in itertools.product(*(range(m+1) for n,m in types)) if sum(n*d for (n,m),d in zip(types,v))==2};seen=set()
    for comp in geometry['components']:
        v=tuple(comp['dimension_vector']);check(v in expected and v not in seen,'one relative graph component per actual source rank vector');seen.add(v);b=expected[v]
        check(comp['source_base_dimension']==b and comp['unit_parameter_dimension']==dimension and comp['graph_dimension']==dimension+b and comp['geometrically_irreducible'] is True and comp['smooth'] is True,'relative product dimensions and irreducibility')
        check(comp['point_status']=='EXACT_FIELD_POINT' and K.mat(comp['map_witness'])==X and K.rank(X)==5,'actual relative graph unit witness')
        P=[[K.read(x) for x in row] for row in comp['source_plane_basis']];Qp=[[K.read(x) for x in row] for row in comp['target_plane_basis']]
        check(len(P)==len(Qp)==2 and all(len(row)==5 for row in P+Qp) and K.rank(P)==K.rank(Qp)==2 and Qp==[K.mv(X,row) for row in P],'actual graph point with Q=X(P)')
        for basis,cycles in [(P,H),(Qp,target_cycles)]:
            S=Span(K)
            for row in basis:S.add(row)
            check(all(S.has(K.mv(h,row)) for h in cycles for row in basis),'graph point satisfies its actual source and target native ideals')
        for E,(n,m),d in zip(projectors,types,v):check(K.rank([K.mv(E,row) for row in P])==n*d,'graph point lies on the addressed irreducible base component')
    check(seen==set(expected) and geometry['status']==('GRAPH_COMPONENTS_CLASSIFIED' if expected else 'EMPTY_SOURCE_INVARIANT_PLANE_BASE'),'complete exact relative graph decomposition on stated open')
    return {'components':len(expected),'dimensions':sorted(dimension+b for b in expected.values()),'scheme':geometry['scheme']}
