package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u32 extends PopupWindow {
    protected Activity a;

    public u32(Activity activity) {
        super(activity);
        this.a = activity;
        d(activity);
    }

    private void d(Activity activity) {
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(i80.e(activity, ea2.d));
        setOutsideTouchable(true);
        setFocusable(true);
        setAnimationStyle(mb2.a);
        setElevation(b(z92.h));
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
