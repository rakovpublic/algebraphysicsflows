#!/usr/bin/env python3
"""Reproduce bounded source discovery and reviewed B classification;not infer source data from code."""
from pathlib import Path
import json,hashlib,re,zipfile,argparse
from lxml import etree as ET
R=Path(__file__).resolve().parents[2]
NS={'w':'http://schemas.openxmlformats.org/wordprocessingml/2006/main','m':'http://schemas.openxmlformats.org/officeDocument/2006/math'}
PATTERN=r'occup|least[- ]matter|candidate spatial direction|directional extent|saturates first'
EXPECTED={'CCDR_v7_10_EN.docx':'05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb','Synthesis_v3_9_EN.docx':'b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6'}
def sha(b):return hashlib.sha256(b).hexdigest()
def main():
 p=argparse.ArgumentParser();p.add_argument('--output',required=True);a=p.parse_args();sources=[];checks=[]
 for name,digest in EXPECTED.items():
  f=R/name;raw=f.read_bytes();assert sha(raw)==digest
  with zipfile.ZipFile(f)as z:xml=z.read('word/document.xml')
  nodes=ET.fromstring(xml).xpath('//w:body//w:p',namespaces=NS);texts=[''.join(x.xpath('.//w:t/text() | .//m:t/text()',namespaces=NS))for x in nodes];hits=[i+1 for i,t in enumerate(texts)if re.search(PATTERN,t,re.I)];context=[20,21,117,123,125,129]if name.startswith('CCDR')else[654]
  records=[]
  for n in sorted(set(hits)|set(context)):
   excluded=name.startswith('CCDR')and n in [120,166]or name.startswith('Synthesis')and n==655
   if excluded:kind='NOT_A_SELECTION_CASE';why='Heading only or unrelated reducing-volume probability statement.'
   elif name.startswith('CCDR')and n in [20,21,131]:kind='UNDERDETERMINED';why='Scalar regional trigger/qualitative first-saturation wording supplies no directional chi_a or q_sat.'
   elif name.startswith('CCDR')and n==124:kind='UNDERDETERMINED';why='Normalized local moment defined symbolically;window/support/origin needed for an instantiated tensor remain unspecified.'
   elif name.startswith('Synthesis')and n==654:kind='FRAME_DATA_ABSENT';why='Fold address declared symbolically;no concrete adapted frame or occupancy tensor supplied by this passage.'
   else:kind='FRAME_AXIS_SELECTION';why='Discrete candidate-axis reading,or its explicitly conditional OP19 consequence,inherits the adapted orthonormal source-frame definition;not continuous optimization or an adopted eigenframe.'
   text=texts[n-1];records.append({'paragraph':n,'matched_search':n in hits,'exact_text':text,'text_sha256':sha(text.encode()),'classification':kind,'reviewed_reason':why,'concrete_physical_frame_supplied':False,'source_defined_directional_saturation_supplied':False,'native_numeric_q_frame':None,'native_q_sat':None})
  sources.append({'path':name,'sha256':digest,'xml_sha256':sha(xml),'body_paragraphs':len(nodes),'search_pattern':PATTERN,'all_match_paragraphs':hits,'explicit_context_paragraphs':context,'reviewed_records':records})
 callsites=[]
 for f in (R/'groupimp/src/main/java').rglob('*.java'):
  raw=f.read_bytes()
  for line,text in enumerate(raw.decode().splitlines(),1):
   if re.search(r'OccupancySelectionTheory\.(sourceFrame|selection|occupancy)\(',text):callsites.append({'path':str(f.relative_to(R)),'line':line,'source_sha256':sha(raw),'text':text.strip(),'scope':'Call site uses the existing centrally classified source-frame/continuous/occupancy family;not every possible argument is executed.'})
 out={'profile':'B3_FULL_PROVIDED_DOCUMENT_TEXT_SEARCH_AND_REVIEWED_CASE_CLASSIFICATION','source_search_scope':'Both complete supplied Word document bodies,all descendant paragraphs including equation text. No external linked documents,figures-only assertions,other versions or full historical source corpus included. Search hits plus explicit context are reviewed,not automatically promoted to science.','sources':sources,'production_call_sites':callsites,'runtime_classification_contract':{'source_frame_missing':'FRAME_DATA_ABSENT','tensor_missing':'UNDERDETERMINED','supplied_non_eigenframe':'FRAME_AXIS_SELECTION','supplied_complete_eigenframe':'EIGENFRAME_CASE','separate_declared_all_direction_spectrum':'CONTINUOUS_SPECTRAL_SELECTION'},'separate_axes':['formal source reading','instantiated field availability','declared mathematical/comparator calculation','source-native physical closure'],'q_frame_never_identified_with_q_sel_by_count_alone':True,'formal_frame_is_not_a_supplied_numeric_frame':True,'continuous_extension_not_adopted_as_discrete_source_rule':True,'source_eigenframe_adopted':False,'source_q_sat_supplied':False,'status':'PASS_BOUNDED_DISCOVERY_AND_REVIEW','full_170_acceptance':False,'checker_sha256':sha(Path(__file__).read_bytes())};Path(a.output).write_text(json.dumps(out,ensure_ascii=False,indent=2)+'\n');print('source documents',len(sources),'paragraphs',sum(s['body_paragraphs']for s in sources),'search hits',sum(len(s['all_match_paragraphs'])for s in sources),'reviewed records',sum(len(s['reviewed_records'])for s in sources),'call sites',len(callsites))
if __name__=='__main__':main()
