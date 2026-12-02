package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalQuaternion;
import java.util.*;

public class VerifyLeftIdealClosure {
    public static void main(String[] args) {
        RationalDixonZ2 b = RationalDixonZ2.basis(0, 1);
        RationalDixonZ2 m = RationalDixonZ2.basis(0, 2);
        RationalDixonZ2 w = RationalDixonZ2.wittIdempotent(true);
        
        RationalDixonZ2 s = m.multiply(w);
        RationalDixonZ2 p = b.multiply(s);
        
        System.out.println("p = b * (m * w) coordinates: " + p.coordinates);
        
        int[][] occupations = {
            {0,0,0,0}, {0,0,0,1}, {1,0,0,0}, {0,1,0,0}, {0,0,1,0},
            {1,0,0,1}, {0,1,0,1}, {0,0,1,1}, {1,1,1,0}, {1,1,1,1},
            {0,1,1,0}, {1,0,1,0}, {1,1,0,0}, {0,1,1,1}, {1,0,1,1}, {1,1,0,1}
        };
        
        List<RationalVector> idealBasis = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            int[] occ = occupations[i];
            int color = occ[0] + 2*occ[1] + 4*occ[2];
            RationalDixonZ2 mono;
            if (occ[3] == 0) {
                mono = RationalDixonZ2.basis(0, color);
            } else {
                mono = RationalDixonZ2.fromQuaternion(RationalQuaternion.J).multiply(RationalDixonZ2.basis(0, color));
            }
            idealBasis.add(mono.multiply(w).toVector());
        }
        
        Rational[][] basisEntries = new Rational[128][16];
        for (int r = 0; r < 128; r++) {
            for (int c = 0; c < 16; c++) {
                basisEntries[r][c] = idealBasis.get(c).get(r);
            }
        }
        RationalMatrix basisMat = new RationalMatrix(basisEntries);
        
        // Calculate the projection of p onto the ideal basis
        // If p is in the span, p = basisMat * x
        // We use the pseudoinverse to find x: x = basisMat_pseudo_inverse * p
        RationalVector pVec = p.toVector();
        RationalVector x = basisMat.pseudoinverse().multiply(pVec);
        
        // Calculate the projection: p_proj = basisMat * x
        RationalVector pProjVec = basisMat.multiply(x);
        
        // Calculate the residual: p_res = p - p_proj
        RationalVector pRes = pVec.subtract(pProjVec);
        
        System.out.println("Basis Matrix Rank: " + basisMat.rank());
        System.out.println("Projection x: " + x.toString());
        System.out.println("Residual vector p - p_proj: " + pRes.toString());
        
        // Check if residual is nearly zero
        boolean isZero = true;
        for(int i=0; i<128; i++) {
            if(pRes.get(i).signum() != 0) {
                isZero = false;
                break;
            }
        }
        
        if (isZero) {
            System.out.println("SUCCESS: p is in the span of the ideal basis.");
        } else {
            System.out.println("FAILURE: p is NOT in the span of the ideal basis.");
            System.out.println("Non-zero residual components: " + 
                java.util.stream.IntStream.range(0, 128).filter(i -> pRes.get(i).signum() != 0).mapToObj(String::valueOf).toList());
        }
    }
}
