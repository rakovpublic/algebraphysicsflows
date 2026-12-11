async function run() {
  const fs = require('fs');
  
  const path = 'D:/git/algebraphysicsflows/groupimp/src/main/java/algebra/imp';
  
  // List of .java files
  const javaFiles = [
    'AbstractAlgebra.java',
    'Algebra.java',
    'AlgebraItem.java',
    'AlgebraItemDecorator.java',
    'Algebra_fixed.java',
    'Algebra_temp.java',
    'MathTool.java',
    'Matrix.java',
    'PhysicsItem.java'
  ];
  
  console.log('=== Checking Java files for BOM and issues ===\n');
  
  let problematicFiles = [];
  
  for (const file of javaFiles) {
    const filePath = path + '/' + file;
    
    try {
      // Read first bytes to check for BOM
      const rawBuffer = fs.readFileSync(filePath, 'binary');
      const hexFirst8 = Buffer.from(rawBuffer.slice(0, 8)).toString('hex');
      
      let hasIssues = false;
      
      // UTF-8 BOM is EF BB BF (first 3 bytes)
      if (hexFirst8.startsWith('efbbbf')) {
        hasIssues = true;
        console.log(`❌ ${file}: Has UTF-8 BOM!`);
      } else {
        // Read as text to check for syntax issues
        let content = '';
        try {
          content = fs.readFileSync(filePath, 'utf8');
          
          const openBraces = (content.match(/\{/g) || []).length;
          const closeBraces = (content.match(/\}/g) || []).length;
          
          if (openBraces !== closeBraces) {
            hasIssues = true;
            console.log(`⚠️  ${file}: Mismatched braces (${openBraces}/${closeBraces})!`);
          } else if (content.trim().length === 0) {
            hasIssues = true;
            console.log(`❌ ${file}: EMPTY FILE!`);
          } else if (content.length < 50) {
            const openParen = (content.match(/\(/g) || []).length;
            const closeParen = (content.match(/\)/g) || []).length;
            
            if (openParen !== closeParen) {
              hasIssues = true;
              console.log(`⚠️  ${file}: Mismatched parentheses!`);
            } else {
              console.log(`✅ ${file}: OK`);
            }
          } else {
            console.log(`✅ ${file}: OK`);
          }
        } catch (e) {
          hasIssues = true;
          console.log(`❌ ${file}: Error - ${e.message}`);
        }
      }
      
      if (hasIssues) {
        problematicFiles.push(file);
      }
    } catch (err) {
      hasIssues = true;
      console.log(`❌ ${file}: Cannot read - ${err.message}`);
      problematicFiles.push(file);
    }
  }
  
  // Remove problematic files
  console.log('\n=== Removing problematic files ===\n');
  
  for (const file of problematicFiles) {
    try {
      fs.unlinkSync(path + '/' + file);
      console.log(`✅ Deleted: ${file}`);
    } catch (err) {
      if (err.code === 'ENOENT') {
        console.log(`⚠️  Already gone or does not exist: ${file}`);
      } else {
        console.log(`❌ Error deleting ${file}: ${err.message}`);
      }
    }
  }
  
  // Also remove the _fixed file as it seems to be a temp file
  const fixedFile = 'Algebra_fixed.java';
  if (!problematicFiles.includes(fixedFile)) {
    try {
      fs.unlinkSync(path + '/' + fixedFile);
      console.log(`✅ Deleted: ${fixedFile} (temporary file)`);
    } catch (err) {
      if (err.code === 'ENOENT') {
        console.log(`⚠️  Already gone or does not exist: ${fixedFile}`);
      } else {
        console.log(`❌ Error deleting ${fixedFile}: ${err.message}`);
      }
    }
  }
  
  console.log('\n=== Cleanup complete ===');
  console.log('Remaining .java files:', javaFiles.filter(f => !problematicFiles.includes(f)).join(', '));
}

run();