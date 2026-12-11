// Fix MSC stub files with proper imports
const fs = require('fs');
const path = require('path');

const rootDir = 'D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/concrete';

// List of MSC stub files to fix
const mscFiles = [
  'MSC03Algebra.java', 'MSC04Algebra.java', 'MSC05Algebra.java', 'MSC06Algebra.java',
  'MSC07Algebra.java', 'MSC08Algebra.java', 'MSC11Algebra.java', 'MSC12F10Algebra.java',
  'MSC14Algebra.java', 'MSC15AxxAlgebra.java', 'MSC17BxxAlgebra.java', 'MSC18ExxAlgebra.java',
  'MSC19xxxAlgebra.java', 'MSC20Algebra.java', 'MSC26AxxAlgebra.java', 'MSC28xxxAlgebra.java',
  'MSC34AxxAlgebra.java', 'MSC35QxxAlgebra.java', 'MSC41AxxAlgebra.java', 'MSC46TxxAlgebra.java',
  'MSC47AxxAlgebra.java', 'MSC51MxxAlgebra.java', 'MSC53CxxAlgebra.java', 'MSC58FxxAlgebra.java',
  'MSC60AxxAlgebra.java', 'MSC62xxxAlgebra.java', 'MSC70ExxAlgebra.java', 'MSC81QxxAlgebra.java'
];

console.log('Fixing MSC stub files with proper imports...');

for (const file of mscFiles) {
  const filePath = path.join(rootDir, file);
  
  // Check if file exists
  if (!fs.existsSync(filePath)) {
    console.log(`File not found: ${file}`);
    continue;
  }
  
  let content = fs.readFileSync(filePath, 'utf8');
  
  // Check current state of imports and class declaration
  const hasAlgebraImport = content.includes('import algebra.Algebra') || 
                           content.includes('import java.io.Serializable') ||
                           content.includes('implements SerializableCore');
  
  console.log(`${file}: has import/implementation: ${hasAlgebraImport}`);
  
  // If it's extending Algebra but not importing, add the import
  if (content.includes('extends Algebra') && !hasAlgebraImport) {
    console.log(`  Adding import algebra.Algebra and SerializableCore`);
    
    // Add imports at top of file after package line
    const fixedContent = content.replace(
      'package algebra.concrete;',
      `package algebra.concrete;

import java.io.Serializable;
import mathematics.core.SerializableCore;`
    );
    
    fs.writeFileSync(filePath, fixedContent, 'utf8');
    console.log(`  Fixed: ${file}`);
  } else if (content.includes('implements SerializableCore') && !hasAlgebraImport) {
    // Already has import but maybe different format
    const imports = content.match(/import.*;/g);
    if (!imports || !imports.some(i => i.includes('java.io.Serializable'))) {
      console.log(`  Adding java.io.Serializable import`);
      
      let newImports = '';
      if (content.includes('package algebra.concrete;')) {
        newImports = '\n\nimport java.io.Serializable;\nimport mathematics.core.SerializableCore;';
      }
      
      const fixedContent2 = content.replace(
        'package algebra.concrete;',
        `package algebra.concrete;${newImports}`
      );
      
      fs.writeFileSync(filePath, fixedContent2, 'utf8');
      console.log(`  Fixed imports for: ${file}`);
    }
  }
}

console.log('Done fixing imports.');
