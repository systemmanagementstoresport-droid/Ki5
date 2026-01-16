package lab1_ps32722_phuongnam;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TestJunit {
   @Test// dung danh dau phuong thuc testcasse
   public void testSetup() {
      String str= "I am done with Junit setup";
      assertEquals("I am done with Junit setup",str);// ss ket qua thuc te testcase vs kq mong doi
   }
}
