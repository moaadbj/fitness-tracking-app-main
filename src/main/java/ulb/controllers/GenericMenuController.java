package ulb.controllers;

import ulb.exceptions.FxmlNotFoundException;

public abstract class GenericMenuController extends GenericController {

    protected abstract void addToLayout();
    protected abstract void refresh();
    protected abstract void onPlusButtonClicked();
    protected abstract void addItem();
    protected abstract void deleteItem();
    protected abstract void backButtonClicked();

    @Override
    public void show() throws FxmlNotFoundException {
        super.show();
        this.addToLayout();
    }
}
