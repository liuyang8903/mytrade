package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jv1 extends PopupWindow {
    protected Activity a;

    public jv1(Activity activity) {
        super(activity);
        this.a = activity;
        d(activity);
    }

    private void d(Activity activity) {
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(c70.e(activity, u02.U));
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(c22.a);
        setElevation(b(p02.h));
        setContentView(a());
    }

    protected abstract View a();

    protected int b(int i) {
        return this.a.getResources().getDimensionPixelSize(i);
    }

    public boolean c() {
        if (!isShowing()) {
            return false;
        }
        dismiss();
        return true;
    }
}
