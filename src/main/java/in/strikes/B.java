package in.strikes;

import org.springframework.stereotype.Component;

@Component
public class B {
    A a;
   public void set(A a){
       this.a = a;
   }
}
