#!/usr/bin/env python3
"""Set explicit Git Unix modes in git-archive ZIP metadata without rebuilding payloads."""
from pathlib import Path
import hashlib,struct,zipfile

def prefix_sha(path,limit):
 h=hashlib.sha256()
 with Path(path).open('rb')as src:
  while limit:
   data=src.read(min(limit,1024*1024));assert data;h.update(data);limit-=len(data)
 return h.hexdigest()

def normalize(path,expected_modes):
 path=Path(path)
 with zipfile.ZipFile(path)as archive:offset=archive.start_dir;entries=archive.infolist()
 before=prefix_sha(path,offset);changed=0;cursor=offset
 with path.open('r+b')as out:
  for item in entries:
   out.seek(cursor);header=out.read(46);assert header[:4]==b'PK\x01\x02';name_len,extra_len,comment_len=struct.unpack_from('<HHH',header,28)
   mode=0o40755 if item.is_dir()else int(expected_modes[item.filename],8)
   made_by=struct.unpack_from('<H',header,4)[0];attributes=struct.unpack_from('<I',header,38)[0];new_made_by=(3<<8)|(made_by&255);new_attributes=(mode<<16)|(attributes&0xffff)
   if made_by!=new_made_by or attributes!=new_attributes:
    out.seek(cursor+4);out.write(struct.pack('<H',new_made_by));out.seek(cursor+38);out.write(struct.pack('<I',new_attributes));changed+=1
   cursor+=46+name_len+extra_len+comment_len
 after=prefix_sha(path,offset);assert before==after,'Compressed payload/local headers must not change'
 with zipfile.ZipFile(path)as archive:
  assert archive.testzip()is None
  for item in archive.infolist():
   if not item.is_dir():assert item.create_system==3 and item.external_attr>>16==int(expected_modes[item.filename],8),item.filename
 return {'kind':'GIT_ARCHIVE_CENTRAL_DIRECTORY_UNIX_MODE_NORMALIZATION_ONLY','changed_entries':changed,'compressed_payload_and_local_headers_unchanged':True,'payload_prefix_sha256':before,'archive_payload_built_by':'git archive','crc_after_normalization':'PASS'}
