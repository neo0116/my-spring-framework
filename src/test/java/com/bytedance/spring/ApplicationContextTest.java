package com.bytedance.spring;

import com.bytedance.myservice.controller.TestController;
import com.bytedance.myservice.service.TestService;
import com.bytedance.spring.context.ApplicationContext;
import com.bytedance.spring.webmvc.servlet.ModelAndView;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class ApplicationContextTest {

    private ApplicationContext context;

    @Before
    public void setUp() {
        context = new ApplicationContext("classpath:application.properties");
    }

    @Test
    public void testBeanDefinitionsLoaded() {
        assertTrue("BeanDefinition 数量应大于 0", context.getBeanDefinitionCount() > 0);
        String[] names = context.getBeanDefinitionNames();
        assertTrue("应包含 testController", Arrays.asList(names).contains("testController"));
    }

    @Test
    public void testGetBeanAndAutowired() throws Exception {
        Object bean = context.getBean("testController");
        assertNotNull(bean);
        assertTrue(bean instanceof TestController);

        TestController controller = (TestController) bean;
        ModelAndView mv = controller.v2("world");
        assertNotNull(mv);
        assertEquals("login", mv.getViewName());
        assertEquals("路人是妖怪", mv.getModel().get("userNick"));
    }

    @Test
    public void testGetServiceBean() throws Exception {
        Object bean = context.getBean("testServiceImpl");
        assertNotNull(bean);
        assertTrue(bean instanceof TestService);
        assertNotNull(((TestService) bean).getName("spring"));
    }
}
