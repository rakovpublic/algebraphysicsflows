async function run() {
    // Run mvn clean compile to check current compilation status
    const command = 'cd "D:\\git\\algebraphysicsflows\\groupimp" && mvn clean compile 2>&1';
    
    try {
        const result = await tools.call("shell", { command, timeout_secs: 300 });
        
        if (result.stderr) {
            console.log("STDERR:", result.stderr);
        }
        
        if (result.stdout) {
            console.log("STDOUT:", result.stdout);
        }
        
    } catch (error) {
        console.log("Error:", error.message);
    }
}

await run();