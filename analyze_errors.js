const fs = require('fs');

async function run() {
  // Read IntegerMatrix.java
  const matrixPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/mathematics/linear/IntegerMatrix.java";
  if (fs.existsSync(matrixPath)) {
    console.log("=== IntegerMatrix.java ===");
    console.log(fs.readFileSync(matrixPath, 'utf8').substring(0, 2500));
  } else {
    console.log("IntegerMatrix.java not found at expected path. Searching...");
  }

  // Read IabsOperation.java  
  const iabsPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/operations/IabsOperation.java";
  if (fs.existsSync(iabsPath)) {
    console.log("\n=== IabsOperation.java ===");
    console.log(fs.readFileSync(iabsPath, 'utf8'));
  } else {
    console.log("IabsOperation.java not found at expected path. Searching...");
  }

  // Read FiniteSimplicialMap.java
  const mapPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/mathematics/topology/FiniteSimplicialMap.java";
  if (fs.existsSync(mapPath)) {
    console.log("\n=== FiniteSimplicialMap.java ===");
    const content = fs.readFileSync(mapPath, 'utf8');
    const lines = content.split('\n');
    for (let i = Math.max(0, 314); i <= Math.min(lines.length, 325); i++) {
      console.log(`${i+1}: ${lines[i]}`);
    }
  } else {
    console.log("FiniteSimplicialMap.java not found at expected path. Searching...");
  }

  // Read AbstractOperation.java
  const abstractOpPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/operations/AbstractOperation.java";
  if (fs.existsSync(abstractOpPath)) {
    console.log("\n=== AbstractOperation.java ===");
    console.log(fs.readFileSync(abstractOpPath, 'utf8'));
  } else {
    console.log("AbstractOperation.java not found at expected path. Searching...");
  }

  // Read OneOperandFlatOperation.java
  const oneOperandPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/operations/flat/OneOperandFlatOperation.java";
  if (fs.existsSync(oneOperandPath)) {
    console.log("\n=== OneOperandFlatOperation.java ===");
    console.log(fs.readFileSync(oneOperandPath, 'utf8'));
  } else {
    console.log("OneOperandFlatOperation.java not found at expected path. Searching...");
  }

  // Read AbelianGroupHomomorphism.java
  const abelianPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/mathematics/structures/AbelianGroupHomomorphism.java";
  if (fs.existsSync(abelianPath)) {
    console.log("\n=== AbelianGroupHomomorphism.java ===");
    console.log(fs.readFileSync(abelianPath, 'utf8'));
  } else {
    console.log("AbelianGroupHomomorphism.java not found at expected path. Searching...");
  }

  // Read IntegerSmithNormalForm.java (Computation class)
  const snfPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/mathematics/linear/IntegerSmithNormalForm.java";
  if (fs.existsSync(snfPath)) {
    console.log("\n=== IntegerSmithNormalForm.java ===");
    console.log(fs.readFileSync(snfPath, 'utf8'));
  } else {
    console.log("IntegerSmithNormalForm.java not found at expected path. Searching...");
  }

  // Read FiniteSimplicialComplex.java
  const simpxPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/SRC/MAIN/JAVA/mathematics/topology/FiniteSimplicialComplex.java";
  if (fs.existsSync(simpxPath)) {
    console.log("\n=== FiniteSimplicialComplex.java ===");
    console.log(fs.readFileSync(simpxPath, 'utf8'));
  } else {
    console.log("FiniteSimplicialComplex.java not found at expected path. Searching...");
  }
}

await run();