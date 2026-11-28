package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1108_Defanging_an_IP_Address {
    public String defangIPaddr(String address) {
        return address.replace(".", "[.]");
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1108_Defanging_an_IP_Address _tcSol = new Solution1108_Defanging_an_IP_Address();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "address = \"1.1.1.1\"");
        try {
            String address = "1.1.1.1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.defangIPaddr(address)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"1[.]1[.]1[.]1\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "address = \"255.100.50.0\"");
        try {
            String address = "255.100.50.0";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.defangIPaddr(address)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"255[.]100[.]50[.]0\"");
        System.out.println();
    }
}