const fs = require('fs');

console.log("=== Root pom.xml ===");
const pomPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/pom.xml";
if (fs.existsSync(pomPath)) {
  const content = fs.readFileSync(pomPath, 'utf8');
  const lines = content.split('\n');
  for (let i = 0; i < Math.min(lines.length, 50); i++) {
    console.log(lines[i]);
  }
} else {
  console.log("pom.xml not found at root");
}

console.log("\n=== GROUPIMP pom.xml ===");
const groupPomPath = "D:/GIT/ALGEBRAPHYSICSFLOWS/GROUPIMP/pom.xml";
if (fs.existsSync(groupPomPath)) {
  const content2 = fs.readFileSync(groupPomPath, 'utf8');
  const lines2 = content2.split('\n');
  for (let i = 0; i < Math.min(lines2.length, 50); i++) {
    console.log(lines2[i]);
  }
} else {
  console.log("GROUPIMP/pom.xml not found");
}
