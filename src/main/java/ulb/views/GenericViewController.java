package ulb.views;

public abstract class GenericViewController<T> extends BaseGenericViewController {

    protected T listener;

    public void setListener(T listener) { this.listener = listener; }
}
