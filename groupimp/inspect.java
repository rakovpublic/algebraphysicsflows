#!/usr/bin/env python3
"""Inspect and repair Java files with encoding issues."""

import os
import re

def inspect_file(filepath):
    """Read file and show content around problematic areas."""
    with open(filepath, 'rb') as f:
        data = f.read()
    
    print(f"File: {filepath}")
    print(f"Size: {len(data)} bytes")
    
    # Find all string literals and check for unclosed quotes
    in_string = False
    quote_char = None
    string_start = 0
    issues = []
    
    for i, b in enumerate(data):
        char = chr(b) if 32 <= b < 127 else '.'
        
        if not in_string:
            if b == ord('"'):
                in_string = True
                quote_char = '"'
                string_start = i
                print(f"  String started at {i}: \"{char}{data[i+1:i+3]}\"")
            elif b == ord("'"):
                in_string = True
                quote_char = "'"
                string_start = i
                # Check if it's a character literal or part of escape
                next_b = data[i+1] if i+1 < len(data) else None
                after_next = data[i+2:i+3] if i+2 < len(data) else ""
                print(f"  Single quote at {i}, next bytes: {hex(next_b)} {after_next}")
        elif in_string:
            if b == ord('\\'):
                # Check what follows the backslash
                if i + 1 < len(data):
                    next_b = data[i+1]
                    if next_b == ord('"'):
                        print(f"  Escaped quote at {i}: \\\" followed by...")
                    elif next_b == ord("'"):
                        print(f"  Escaped single quote at {i}: \\' followed by...")
                    elif next_b == ord('\\'):
                        print(f"  Double backslash at {i}: \\\\ - continuation escape")
            if b in (ord('"'), ord("'")) and quote_char:
                # Check if this matches the opening quote type
                if b == quote_char:
                    prev = data[i-1] if i > 0 else None
                    if prev != ord('\\'):
                        print(f"  String ended at {i} - properly closed")
                        in_string = False
    
    print("\n--- End of file analysis ---\n")

def fix_file(filepath):
    """Fix encoding issues in a Java file."""
    try:
        with open(filepath, 'rb') as f:
            content = bytearray(f.read())
        
        # Fix pattern 1: \\" followed by something that isn't closing the string properly
        # Find \\" patterns and check if they're inside strings or at end
        i = 0
        while i < len(content):
            if content[i:i+3] == b'\\\\"':  # backslash-doublequote
                # Check what comes after
                after = content[i+3:i+6] if i+6 <= len(content) else b''
                
                # If this is followed by non-quote character, likely needs fixing
                if after and after[0] not in (ord('"'), ord("'"), 10, 13):
                    # Remove the backslash - turns \" into "
                    content[i] = 0  # null out the backslash
                    print(f"Fixed at {i}: removed backslash from \\\" sequence")
                i += 1
        
        with open(filepath, 'wb') as f:
            f.write(bytes(content))
        
        return True
    except Exception as e:
        import traceback
        print(f"Error fixing {filepath}: {e}")
        traceback.print_exc()
        return False

if __name__ == "__main__":
    # Test on one file first
    test_file = "src/main/java/mathematics/core/OperationCatalog.java"
    inspect_file(test_file)
