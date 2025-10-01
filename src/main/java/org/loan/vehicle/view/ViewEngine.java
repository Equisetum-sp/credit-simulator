package org.loan.vehicle.view;

import java.util.Stack;

@Deprecated
public class ViewEngine {
    public static enum Code{
        REFRESH,
        RETURN,
        EXIT
    }

    public static final Stack<IView> VIEW_STACK = new Stack<>();
    public static boolean isRunning = false;

    private ViewEngine() {}

    public static void run() throws Exception{
        if (isRunning){
            System.out.println("Engine is already running");
            return;
        }

        if (VIEW_STACK.empty()){
            System.out.println("View stack is empty");
            return;
        }

        isRunning = true;
        VIEW_STACK.peek().show();
    }
}
