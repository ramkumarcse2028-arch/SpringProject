package in.strikes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
@Component
public class CardService implements BeanNameAware, ApplicationContextAware
        /*implements InitializingBean, DisposableBean*/ {

    Map<Integer, String> mp;

    public CardService() {
        mp = new HashMap<>();
        System.out.println("CartService constructor called");
    }
    @Override  //implements wala hai
    public void setBeanName(String name) {
        System.out.println("Bean name is " + name);
    }

    @Override  //implements wala hai
    public void setApplicationContext(ApplicationContext applicationContext)
            throws BeansException {
        System.out.println("ApplicationContext name is " +
                applicationContext.getClass());
    }
    @PostConstruct
    public void start2() {
        System.out.println("Bean is Ready");
        mp.put(1, "Aditya");
        mp.put(2, "Rohit");
    }

    public void addToCart() {
        System.out.println("Added to cart");
    }

    public String getValue(int key) {
        return mp.get(key);
    }

    @PreDestroy
    public void stop() {
        mp.clear();
        System.out.println("Bean is getting destroyed");
    }

   /* public void stop() {
        mp.clear();
        System.out.println("Bean is getting destroyed");
    }

    @Override
    public void destroy() throws Exception {
        mp.clear();
        System.out.println("Bean is getting destroyed");
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Bean is Ready");
        mp.put(1, "Aditya");
        mp.put(2, "Rohit");
   }

    public void start() {
        System.out.println("Bean is Ready");
        mp.put(1, "Aditya");
        mp.put(2, "Rohit");
    }*/
}
/*
Lifecycle mechanism     When it executes

Constructor             Object creation
@PostConstruct          After dependency injection
afterPropertiesSet()    InitializingBean callback
Custom initMethod       Custom initialization
@PreDestroy             Before bean destruction
destroy()               DisposableBean callback
Custom destroyMethod    Custom destruction
 */