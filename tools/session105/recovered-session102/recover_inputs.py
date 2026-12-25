#!/usr/bin/env python3
"""Source recovery only: no test,compiler or mathematical checker is executed."""
import hashlib,json,re,subprocess,zipfile
from pathlib import Path
from lxml import etree
ROOT=Path(__file__).resolve().parents[2]
WORK=next(p for p in ROOT.parents if (p/'uploads/CCDR_v7_10_EN.docx').exists())
OUT=ROOT/'docs/audit/session102';OUT.mkdir(parents=True,exist_ok=True)
def digest(b):return hashlib.sha256(b).hexdigest()
def put(name,obj): (OUT/name).write_text(json.dumps(obj,ensure_ascii=False,indent=2)+'\n')
selections={'CCDR_v7_10_EN.docx':[('1.1','1.2'),('2.','3.'),('3.1','3.2'),('3.6','3.7'),('3.7','4.')], 'Synthesis_v3_9_EN.docx':[('9.3','9.4'),('21.2','21.3'),('21.9','22.')]}
pack=[]
for name,ranges in selections.items():
    p=WORK/'uploads'/name;b=p.read_bytes()
    with zipfile.ZipFile(p) as z: xml=z.read('word/document.xml')
    ns={'w':'http://schemas.openxmlformats.org/wordprocessingml/2006/main'}
    dom=etree.fromstring(xml);paras=[''.join(x.itertext()) for x in []]
    paras=[''.join(x.xpath('.//w:t/text()',namespaces=ns)) for x in dom.xpath('//w:body//w:p',namespaces=ns)]
    excerpts=[]
    for start,end in ranges:
        pat=lambda s: re.compile(r'^'+re.escape(s)+(r'\s' if not s.endswith('.') else r'\s'))
        candidates=[i for i,t in enumerate(paras) if pat(start).search(t.strip())]
        if not candidates:
            # Some Word headings omit punctuation after a section number.
            candidates=[i for i,t in enumerate(paras) if re.match(r'^'+re.escape(start.rstrip('.'))+r'\s',t.strip())]
        if not candidates: raise RuntimeError('source heading not found:'+name+':'+start)
        i=candidates[0]
        stops=[j for j in range(i+1,len(paras)) if re.match(r'^'+re.escape(end.rstrip('.'))+r'(?:\.|\s)',paras[j].strip())]
        j=stops[0] if stops else len(paras)
        excerpts.append({'section':start,'paragraph_index_convention':'1-based word/document.xml body descendant w:p;no invented page numbers','start_paragraph':i+1,'end_paragraph':j,'paragraphs':[{'paragraph':k+1,'quote':paras[k]} for k in range(i,j) if paras[k].strip()]})
    pack.append({'file':str(p.relative_to(WORK)),'sha256':digest(b),'word_document_xml_sha256':digest(xml),'excerpts':excerpts})
put('SOURCE_PACK.json',{'recovery':'Fresh supplied bytes;section and Word XML paragraph identities,not page estimates','documents':pack})
author=(OUT/'AUTHOR_DECISIONS_SOURCE_S102.md').read_bytes()
followpath='docs/audit/inputs/AD224_232_AUTHOR_20261224.md'
local=subprocess.check_output(['git','show','72a86e1d:'+followpath],cwd=ROOT)
# Materialize exactly read candidate bytes only in scratch,not as a second adoption source.
Path('/tmp/ccdr-s102/local-author-followup.md').write_bytes(local)
put('AUTHOR_DECISIONS_S102.json',{'binding_source':'User-supplied S102 prompt,AD224..229 block transcribed verbatim into AUTHOR_DECISIONS_SOURCE_S102.md','utf8_sha256':digest(author),'verbatim_text':author.decode(),'local_followup':{'independently_found_and_read':True,'commit':'72a86e1de3a24084f5405fdd87519c8a488b4f29','path':followpath,'sha256':digest(local),'byte_equal_to_supplied_s102_block':local==author,'comparison_scope':'Earlier author-answer record has different wrapper/scope;does not supersede supplied S102 wording'},'adopted':{'AD-224':'YES — retain the default.','AD-225':'SOURCE_CONDITIONAL.','AD-226':'SEQUENTIAL CORE RETAINED.','AD-227':'FIXED-ATLAS RECONCILIATION REQUIRED.','AD-228':'REPORT BOTH; ADOPT NEITHER.','AD-229':'NO IMPORTED E8 INDUCTION.'},'pending':{**{f'AD-{i}':'UNCHANGED_PENDING_DEFAULT;no independent exact new answer recovered' for i in range(219,224)},**{f'AD-{i}':'UNANSWERED' for i in range(230,233)},'AD-85':'PENDING','AD-97':'NOT YET'},'comparison':'STRICT/AD-94 governing;SPLIT_ALL separately reported','AD-93':'SOURCE_CONDITIONAL','next_new_question':'AD-233','rules':'Rules197–208 and C61–C72 remain in their exact historical namespace;new controls use S102 descriptive names'})
decisions=json.loads((OUT/'AUTHOR_DECISIONS_S102.json').read_text())
history=json.loads(Path('/tmp/ccdr-s102/author-s101.json').read_text())
old=history['carry_forward_ledger']['decisions']
decisions['historical_pending_defaults']=[x for x in old if x['id'] in [f'AD-{i}' for i in range(219,224)]]
lockfile=WORK/'uploads/SESSION101_PROMPT_T8231-T8400_UPDATED(3).md'
sol=WORK/'uploads/SESSION101_PROMPT_T8231-T8400_SOL61.md'
decisions['rule_namespaces']={'uploaded_scientific_specification':{'path':str(lockfile.relative_to(WORK)),'sha256':digest(lockfile.read_bytes()),'ids':'Rules197–208,C61–C72'},'Sol61_execution_adaptation':{'path':str(sol.relative_to(WORK)),'sha256':digest(sol.read_bytes())},'public_lock_ledger':{'commit':'b544a636852cde86fc2a1968de6ab894b432370b','path':'docs/audit/CORRECTION_LOCKS_S101.json','sha256':digest(Path('/tmp/ccdr-s102/locks.json').read_bytes()),'source_prompt_sha256':json.loads(Path('/tmp/ccdr-s102/locks.json').read_text())['source_prompt_sha256']},'new_controls':'S102-descriptive;no historical ID reassignment'}
put('AUTHOR_DECISIONS_S102.json',decisions)
# Freeze raw comparator mathematics, not Java-generated expected answers.
raw={'field':'Q','affine':[{'id':'identified','A':[[1,1],[2,2]],'b':[3,6],'c':[2,2]}, {'id':'nonidentified','A':[[1,0]],'b':[2],'c':[0,1]}, {'id':'inconsistent','A':[[1,0],[1,0]],'b':[0,1],'c':[1,0]}, {'id':'chi-energy','A':[[0,0,0,1,1]],'b':[0],'c':[4,4,-4,0,0]}], 'composites':[{'id':'nonadditive','L':[[0,0],[0,1]],'K':[[0,0],[0,1]]},{'id':'additive','L':[[0,0],[0,1]],'K':[[1,0],[0,0]]}], 'ordinary_moment_comparator':{'extents':[1,1,1,3],'rho':1,'kernel':'ordinary uniform central second moment;not source-native'}, 'source_occupancy_kernel':'WINDOW_CENTERING_NORMALISATION_NOT_SPECIFIED', 'capacity':[{'chi_minus':'1/2','f':'1/3','phi':'1/3'},{'chi_minus':'1','f':'1/3','phi':'1/3'},{'chi_minus':'1/2','f':'0','phi':'1/3'}], 'p7':{'complexes':16,'components':17,'occurrences':81,'copies_left':[2]*16,'copies_right':[3]*16,'target_rank':2,'obstructed_component':'15:0','split_type':[[1,1],[4,1]]}, 'hypotheses':{'H1_excluded_from_composite_evaluator':True,'native_physical_projection_provided':False}}
(ROOT/'tools/session102/raw_inputs.json').write_text(json.dumps(raw,indent=2)+'\n')
print(json.dumps({'documents':[(x['file'],x['sha256'],[(y['section'],y['start_paragraph'],y['end_paragraph']) for y in x['excerpts']]) for x in pack],'decision_sha256':digest(author),'local_followup_sha256':digest(local)},indent=2))
