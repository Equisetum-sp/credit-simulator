package com.credit.simulator.view;

public abstract class ProcessView extends BaseView {
    protected void showSubtitle(String subtitle){
        System.out.printf("------ %s %n", subtitle);
    }

    @Override
    public void show() throws Exception {
        showProcess();
    }

    protected abstract void showProcess() throws Exception;
}
