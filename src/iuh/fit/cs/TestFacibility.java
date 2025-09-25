/**
 * @description: Test
 * @author: Bui Nguyen Thanh Phi
 * @version: 1.0
 * @created: Sep 5, 2025 9:55:21 AM
 */

package iuh.fit.cs;

public class TestFacibility {
	public static void main(String[] args) {
		
		Table b1 = new Table("B001", Material.WOOD, Size.BIG, 4, 1.5, 0.8);
        System.out.printf("%s: %.2f kg\n", b1.getId(), b1.Weight());

        Chair g1 = new Chair("G001", Material.PLASTIC, Size.FIT, 4, true);
        System.out.printf("%s: %.2f kg\n", g1.getId(), g1.Weight());

        Chair g2 = new Chair("G002", Material.METAL, Size.SMALL, 3, false);
        System.out.printf("%s: %.2f kg\n", g2.getId(), g2.Weight());
        
        try {
        	Chair g3 = new Chair(" ", Material.WOOD, Size.FIT, 4, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
        	Table b2 = new Table("B002", Material.PLASTIC, Size.SMALL, -1, 1.0, 1.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
	}
}

