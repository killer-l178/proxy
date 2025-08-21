package proxy;

/**
 * @Description
 * @Author Liyy
 * @Date 2025/8/20
 */
public interface MyHandler {
    String functionBody(String methodName);

    default void setProxy(MyInterface proxy) {

    }
}
