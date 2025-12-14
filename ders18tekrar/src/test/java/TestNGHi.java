import org.testng.annotations.*;

public class TestNGHi {

       @BeforeMethod
    public void beforeMethod(){
           int calistigiGun = 18;
                     int maas = calistigiGun * 2000;
           int prim = MaasPrim.hesaplama(calistigiGun);
           int toplamMaas = maas + prim;

           System.out.println("Toplam maaş: " + toplamMaas);
           System.out.println("Prim durumu: " + MaasPrim.primDurumu(calistigiGun));
        System.out.println("Toplam Maaş ve Prim durumu hesaplandı");

    }
    @Test
    public void TestCase1() {

        System.out.println("maas ve prim testi başlatıldı");
    }
   
    @AfterMethod
    public void afterMethod() {
        System.out.println("test sonlandırıldı");
    }


    }
