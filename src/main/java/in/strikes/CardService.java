package in.strikes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.DisposableBean;

import java.util.HashMap;
import java.util.Map;

@Component
@Lazy
//@Scope("Prototype")  // why ? To avoid memory leak
public class CardService implements BeanNameAware, ApplicationContextAware /*DisposableBean/*implements InitializingBean*/ {//implements InitializingBean use karne ke liye afterPropertiesSet implement karna parega
    Map<Integer , String > mp;
    public CardService(){
        mp = new HashMap<>();
        System.out.println(" Card service constructor called  ");

    }
   /* @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println(" Bean is ready ");
        mp.put(1, "Ram");
        mp.put(2, "santosh");
    } */
   /* public void start(){  //ye  init constructor hai
        System.out.println(" Bean is ready ");
        mp.put(1, "Ram");
        mp.put(2, "santosh");
    } */
   /* public void stop(){
        mp.clear();
        System.out.println(" Bean is getting Destroy");
    } */
   @PreDestroy
    public void stop(){
        mp.clear();
        System.out.println(" Bean is getting Destroy");
    }
   @Override
   public void setBeanName(String name) {
       System.out.println(" Bean name is " + name);
   }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("ApplicationContext name is  " + applicationContext.getClass());
    }
   @PostConstruct
    public void start2(){
        System.out.println(" Bean is ready ");
        mp.put(1, "Ram");
        mp.put(2, "santosh");
    }
    public void Card(){
        System.out.println(" Add to card ");
    }
    public String getValue(int key){
        return mp.get(key);
    }


    /*@Override
    public void destroy() throws Exception { // DisposableBean ka method hai
        mp.clear();
        System.out.println(" Bean is getting Destroy");
    } */
}
