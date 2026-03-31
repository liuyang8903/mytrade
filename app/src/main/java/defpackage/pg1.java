package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import net.metaquotes.metatrader4.tools.Journal;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pg1 implements d42, u2, e42 {
    private WeakReference a;
    private PopupWindow b = null;

    private static void e(PopupWindow popupWindow) {
        WindowManager c;
        View view = popupWindow.getBackground() == null ? (View) popupWindow.getContentView().getParent() : (View) popupWindow.getContentView().getParent().getParent();
        if (view == null || (c = qk2.c(popupWindow.getContentView().getContext())) == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
        layoutParams.flags = 2;
        layoutParams.dimAmount = 0.2f;
        c.updateViewLayout(view, layoutParams);
    }

    private View g() {
        Activity activity;
        Window window;
        WeakReference weakReference = this.a;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    @Override // defpackage.d42, defpackage.e42
    public void a(PopupWindow popupWindow, View view, int i, int i2) {
        b();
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

    @Override // defpackage.e42
    public void b() {
        PopupWindow popupWindow = this.b;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.b = null;
    }

    @Override // defpackage.e42
    public void c(PopupWindow popupWindow, View view) {
        a(popupWindow, view, 0, 0);
    }

    @Override // defpackage.e42
    public boolean d(PopupWindow popupWindow) {
        PopupWindow popupWindow2 = this.b;
        if (popupWindow2 != popupWindow && popupWindow2 != null) {
            b();
        }
        View g = g();
        if (g != null) {
            try {
                popupWindow.showAtLocation(g, 80, 0, 0);
                e(popupWindow);
            } catch (RuntimeException e) {
                Journal.add("Android", "unable to show window[%1$s]", e.getMessage());
            }
        }
        this.b = popupWindow;
        return true;
    }

    @Override // defpackage.u2
    public void f(Activity activity) {
        this.a = new WeakReference(activity);
    }
}
