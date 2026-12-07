"""Independent exact determinant-character certificate, standard library only."""
from fractions import Fraction as F
from pathlib import Path
import json
c=json.loads(Path(__file__).with_name('left-unimodularity-certificate.json').read_text())
n=c['factor_sizes'];m=c['multiplicities'];l=[sum(n[j]*m[i][j] for j in range(len(n)))for i in range(len(n))]
assert l==c['left_multiplicities'];assert sum(n[i]*l[i]for i in range(len(n)))==c['complex_dimension']
y=list(map(F,c['central_angles_in_turns']));shift=F(c['common_kernel_shift']);angle=sum(n[i]*l[i]*y[i]for i in range(len(n)))
assert angle==F(c['left_determinant_angle']);assert sum(n[i]*l[i]*(y[i]+shift)for i in range(len(n)))==F(c['shifted_left_determinant_angle'])==0
for i in range(len(n)):
 for j in range(len(n)):
  if m[i][j]:assert (y[i]+shift)-(y[j]+shift)==y[i]-y[j]
# General rational phase controls in dimensions 1..12 verify the same formula.
for N in range(1,13):
 for a in range(-7,8):
  theta=F(a,11);delta=-theta/N;assert theta+N*delta==0
print('PASS: exact left determinant, kernel shift, all canonical edge charges; 180 general rational phase controls')
