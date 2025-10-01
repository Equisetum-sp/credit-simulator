package org.loan.vehicle.view;

public abstract class DataView implements IView{
    protected void showSubtitle(String subtitle){
        System.out.printf("------ %s %n", subtitle);
    }

    @Override
    public void show() throws Exception {
        showData();
    }

    protected abstract void showData() throws Exception;
}
