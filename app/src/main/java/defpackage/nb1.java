package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nb1 implements sv1, b3, tv1 {
    private WeakReference a;
    private PopupWindow b = null;

    private static void d(PopupWindow popupWindow) {
        WindowManager c;
        View contentView = popupWindow.getBackground() == null ? Build.VERSION.SDK_INT >= 23 ? (View) popupWindow.getContentView().getParent() : popupWindow.getContentView() : Build.VERSION.SDK_INT >= 23 ? (View) popupWindow.getContentView().getParent().getParent() : (View) popupWindow.getContentView().getParent();
        if (contentView == null || (c = u92.c(popupWindow.getContentView().getContext())) == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) contentView.getLayoutParams();
        layoutParams.flags = 2;
        layoutParams.dimAmount = 0.2f;
        c.updateViewLayout(contentView, layoutParams);
    }

    private View e() {
        Activity activity;
        Window window;
        WeakReference weakReference = this.a;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    @Override // defpackage.sv1, defpackage.tv1
    public void a(PopupWindow popupWindow, View view, int i, int i2) {
        g();
        this.b = popupWindow;
        if (view == null) {
            return;
        }
        View rootView = view.getRootView();
        if (rootView == null) {
            rootView = view;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int i3 = i + rect.left;
        int i4 = i2 + rect.top;
        rootView.getGlobalVisibleRect(rect);
        int i5 = i3 - rect.left;
        int i6 = i4 - rect.top;
        if (popupWindow != null) {
            try {
                popupWindow.showAsDropDown(rootView, i5, (i6 - rootView.getHeight()) + view.getHeight());
            } catch (RuntimeException e) {
                Journal.add("Android", "unable to show window[%1$s]", e.getMessage());
            }
        }
    }

    @Override // defpackage.tv1
    public void b(PopupWindow popupWindow, View view) {
        a(popupWindow, view, 0, 0);
    }

    @Override // defpackage.tv1
    public boolean c(PopupWindow popupWindow) {
        PopupWindow popupWindow2 = this.b;
        if (popupWindow2 != popupWindow && popupWindow2 != null) {
            g();
        }
        View e = e();
        if (e != null) {
            try {
                popupWindow.showAtLocation(e, 80, 0, 0);
                d(popupWindow);
            } catch (RuntimeException e2) {
                Journal.add("Android", "unable to show window[%1$s]", e2.getMessage());
            }
        }
        this.b = popupWindow;
        return true;
    }

    @Override // defpackage.b3
    public void f(Activity activity) {
        this.a = new WeakReference(activity);
    }

    public void g() {
        PopupWindow popupWindow = this.b;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.b = null;
    }
}
