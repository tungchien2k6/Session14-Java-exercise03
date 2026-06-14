import java.util.InputMismatchException;
import java.util.Scanner;

public class RutTienNganHang {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soDu = 1000000;           // Số dư ban đầu: 1.000.000đ
        final double SO_DU_TOI_THIEU = 50000;  // Số dư tối thiểu: 50.000đ

        System.out.println("=== MÔ PHỎNG RÚT TIỀN NGÂN HÀNG ===");
        System.out.printf("Số dư hiện tại: %,d VNĐ\n", (long) soDu);
        System.out.println("Số dư tối thiểu phải duy trì: 50.000 VNĐ\n");

        try {
            System.out.print("Nhập số tiền muốn rút: ");
            double soTienRut = sc.nextDouble();

            // Kiểm tra số tiền rút có hợp lệ không
            if (soTienRut <= 0) {
                System.out.println("Lỗi: Số tiền rút phải lớn hơn 0!");
            }
            // Kiểm tra số tiền rút có vượt quá số dư không
            else if (soTienRut > soDu) {
                System.out.println("Lỗi: Số tiền rút vượt quá số dư!");
            }
            // Kiểm tra số dư sau khi rút có nhỏ hơn mức tối thiểu không
            else if (soDu - soTienRut < SO_DU_TOI_THIEU) {
                System.out.println("Lỗi: Tài khoản phải duy trì số dư tối thiểu 50.000 đồng!");
            }
            // Rút tiền thành công
            else {
                soDu -= soTienRut;
                System.out.println("\nRÚT TIỀN THÀNH CÔNG!");
                System.out.printf("Số tiền đã rút: %,d VNĐ\n", (long) soTienRut);
                System.out.printf("Số dư còn lại: %,d VNĐ\n", (long) soDu);
            }

        }
        catch (InputMismatchException e) {
            System.out.println("Lỗi: Vui lòng nhập một số hợp lệ!");
            System.out.println("(Không được nhập chữ, ký tự đặc biệt hoặc số thập phân có chữ)");
        }
        catch (Exception e) {
            System.out.println("Đã xảy ra lỗi không xác định!");
        }
        finally {
            sc.close();
        }
    }
}