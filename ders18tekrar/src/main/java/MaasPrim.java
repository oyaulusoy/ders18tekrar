public class MaasPrim {

    public static void main(String[] args) {

        int calistigiGun = 18;
        int maas = calistigiGun * 2000;

        int prim = hesaplama(calistigiGun);
        int toplamMaas = maas + prim;

        System.out.println("Toplam maaş: " + toplamMaas);
        System.out.println("Prim durumu: " + primDurumu(calistigiGun));
    }

    public static int hesaplama(int calistigiGun) {
        if (calistigiGun > 25) {
            return (calistigiGun - 25) * 3000;
        } else if (calistigiGun > 20) {
            return (calistigiGun - 20) * 1000;
        } else {
            return 0;
        }
    }

    public static String primDurumu(int calistigiGun) {
        return (calistigiGun > 25) ? "Yüksek prim"
                : (calistigiGun > 20) ? "Orta prim"
                : "Prim yok";
    }
}
