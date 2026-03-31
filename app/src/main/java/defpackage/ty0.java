package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import defpackage.vy0;
import java.util.Calendar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ty0 implements View.OnTouchListener {
    private long m;
    private final Guideline n;
    private final View o;
    private final boolean s;
    private float p = 0.0f;
    private float q = 0.0f;
    private float r = 0.0f;
    private float t = 0.01f;
    private float u = 100.0f;

    public ty0(Guideline guideline, View view, boolean z) {
        this.n = guideline;
        this.o = view;
        this.s = z;
    }

    private float f(MotionEvent motionEvent, boolean z) {
        if (this.s) {
            return this.r + ((motionEvent.getRawY() - this.p) / this.o.getMeasuredHeight());
        }
        return this.r + ((z ? this.q - motionEvent.getRawX() : motionEvent.getRawX() - this.q) / this.o.getMeasuredWidth());
    }

    public float a() {
        return ((ConstraintLayout.LayoutParams) this.n.getLayoutParams()).c;
    }

    public vy0 b() {
        return new vy0.c(c().c);
    }

    protected ConstraintLayout.LayoutParams c() {
        return (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
    }

    public float d() {
        return this.u;
    }

    public float e() {
        return this.t;
    }

    public void h(float f) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.c = f;
        this.n.setLayoutParams(layoutParams);
    }

    protected void i(ConstraintLayout.LayoutParams layoutParams) {
        this.n.setLayoutParams(layoutParams);
    }

    public void j(float f) {
        this.u = f;
    }

    public void k(float f) {
        this.t = f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (view != null && view.isClickable()) {
                view.setBackgroundResource(R.color.drawer_background_other);
            }
            this.m = Calendar.getInstance().getTimeInMillis();
            this.p = motionEvent.getRawY();
            this.q = motionEvent.getRawX();
            this.r = ((ConstraintLayout.LayoutParams) this.n.getLayoutParams()).c;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return false;
            }
            float f = f(motionEvent, ab3.z(view) == 1);
            float e = e();
            float d = d();
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
            layoutParams.c = Math.min(Math.max(f, e), d);
            this.n.setLayoutParams(layoutParams);
            return true;
        }
        if (view != null && view.isClickable()) {
            view.setBackground(null);
            this.o.invalidate();
        }
        if (Calendar.getInstance().getTimeInMillis() - this.m > 200 || view == null || !view.isClickable()) {
            g();
        } else {
            view.performClick();
        }
        return true;
    }

    protected void g() {
    }
}
