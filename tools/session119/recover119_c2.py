#!/usr/bin/env python3
"""Read-only source passage inventory. No operator synthesis or physical claims.
Paragraph ordinals identify XML nodes, not page numbers. Full source hashes bind
all inspected bytes; keyword hits locate passages and do not prove independence.
"""
import argparse,hashlib,json,pathlib,re,zipfile
from lxml import etree
W='http://schemas.openxmlformats.org/wordprocessingml/2006/main';M='http://schemas.openxmlformats.org/officeDocument/2006/math'
PATTERNS={
 'spectral_action':r'L_SM\s*=|Tr\(f\(D(?:_CDT)?/Λ\)\)',
 'operator':r'D_CDT|Neuberger|Becher|Ginsparg|overlap.Dirac|overlap operator|lattice Dirac|anti.Hermitian',
 'domain_pairing':r'off.shell|self.adjoint|spin structure|fermion multiplet|charge conjugation|Hilbert|boundary conditions|compactly supported',
 'fold_profile':r'orbifold parity|ψ\(y\)|normal.profile|massless zero mode|closed or orbifolded',
 'source_limit':r'full derivations are kept|companion technical|not derived by the chain|Construct the lattice Dirac|PROTOTYPE_ONLY|PROTOTYPE.ONLY',
 'scalar':r'Higgs field decomposes|Higgs as amplitude|choice of finite space'
}
def sha(b):return hashlib.sha256(b).hexdigest()
def text(p):
 s=[]
 for n in p.iter():
  if n.tag in ['{'+W+'}t','{'+W+'}delText','{'+M+'}t']:s.append(n.text or '')
  elif n.tag in ['{'+W+'}br','{'+W+'}cr','{'+W+'}tab']:s.append(' ')
 return re.sub(r'\s+',' ',''.join(s)).strip()
def inspect(path):
 blob=path.read_bytes();parts=[];hits=[];head='';index=0
 with zipfile.ZipFile(path) as z:
  names=z.namelist();selected=[n for n in names if re.fullmatch(r'word/(document|footnotes|endnotes|comments|header\d+|footer\d+)\.xml',n)]
  for name in sorted(selected):
   b=z.read(name);root=etree.fromstring(b);ps=list(root.iter('{'+W+'}p'));info={'part':name,'sha256':sha(b),'paragraphs':len(ps),'math_nodes':sum(1 for n in root.iter() if n.tag in ['{'+M+'}oMath','{'+M+'}oMathPara']),'drawing_nodes':len(root.findall('.//{'+W+'}drawing')),'object_nodes':len(root.findall('.//{'+W+'}object')),'tracked_insertions':len(root.findall('.//{'+W+'}ins')),'tracked_deletions':len(root.findall('.//{'+W+'}del')),'nested_paragraphs':sum(1 for p in ps if any(c.tag=='{'+W+'}p' for c in list(p.iter())[1:]))};parts.append(info)
   for i,p in enumerate(ps,1):
    t=text(p)
    if re.match(r'^\d+(?:\.\d+)*\.?\s',t):head=t[:180]
    labels=[k for k,v in PATTERNS.items() if re.search(v,t,re.I)]
    if labels:hits.append({'id':path.stem+':'+name+':p'+str(i),'part':name,'paragraph':i,'nearest_numbered_heading':head,'categories':labels,'text':t,'text_sha256':sha(t.encode())})
  invisible=[n for n in names if n.startswith(('word/media/','word/embeddings/'))]
 return {'file':str(path),'sha256':sha(blob),'parts':parts,'media_or_embedded_objects':invisible,'extraction':'XML text in run order including OMML text and tracked-deletion text; part inventories disclose nontext content. Keyword index is navigational, not a proof of absence or physical underdetermination.','passages':hits}
def main():
 p=argparse.ArgumentParser();p.add_argument('--output',required=True);a=p.parse_args();docs=[inspect(pathlib.Path(f)) for f in ['uploads/Synthesis_v3_9_EN(3).docx','uploads/CCDR_v7_10_EN(1).docx']];v={'schema':'S119C2_AUTHORIZED_SOURCE_PASSAGE_INVENTORY','source_documents':docs,'search_patterns':PATTERNS,'manuscript':'uploads/CCDR_SM_Derivation_Manuscript.pdf inspected separately with read; historical supplemental audit, not promoted to new source authority. No operator definition recovered there.','core_modified':False,'mathematical_acceptance':False};pathlib.Path(a.output).parent.mkdir(parents=True,exist_ok=True);pathlib.Path(a.output).write_text(json.dumps(v,ensure_ascii=False,indent=2)+'\n');print(json.dumps([{'file':d['file'],'sha256':d['sha256'],'parts':d['parts'],'media_or_embedded_objects':d['media_or_embedded_objects'],'indexed_passages':len(d['passages'])} for d in docs],indent=2))
if __name__=='__main__':main()
