package defpackage;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class m51 implements View.OnTouchListener {
    private final Dialog m;
    private final int n;
    private final int o;
    private final int p;

    public m51(Dialog dialog, Rect rect) {
        this.m = dialog;
        this.n = rect.left;
        this.o = rect.top;
        this.p = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = this.n + findViewById.getLeft();
        int width = findViewById.getWidth() + left;
        if (new RectF(left, this.o + findViewById.getTop(), width, findViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            int i = this.p;
            obtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.m.onTouchEvent(obtain);
    }
}
