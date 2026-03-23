package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f;
import java.util.List;
import net.metaquotes.channels.CustomScrollView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class rv1 extends PopupWindow {
    private final Activity a;
    private g70 b;
    private CustomScrollView c;
    private LinearLayout d;
    private FrameLayout e;
    private RecyclerView f;
    private View g;
    private RecyclerView h;
    private pq1 i;
    private final ke1 j;
    private p61 k;
    private float l;
    private RecyclerView.y m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends RecyclerView.y {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements pq1 {
        b() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(i70 i70Var) {
            rv1.this.j.t(i70Var);
            rv1.this.dismiss();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends AnimatorListenerAdapter {
        final /* synthetic */ dx0 a;

        c(dx0 dx0Var) {
            this.a = dx0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                dx0Var.a();
            }
        }
    }

    public rv1(Activity activity, ke1 ke1Var) {
        super(-1, -1);
        this.m = new a();
        setInputMethodMode(2);
        this.a = activity;
        this.j = ke1Var;
        l();
    }

    private void A(View view, float f, int i) {
        B(view, f, i, null);
    }

    private void B(final View view, float f, int i, dx0 dx0Var) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(view.getY(), view.getY() + f);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(i);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qv1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.addListener(new c(dx0Var));
        ofFloat.start();
    }

    private void h(View view) {
        view.setOnClickListener(null);
        view.setOnLongClickListener(null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i));
            }
        }
    }

    private void i() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.k(this.m);
        }
    }

    private void j() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            recyclerView.c1(this.m);
        }
    }

    private void k() {
        Activity activity;
        if (Build.VERSION.SDK_INT < 31 || (activity = this.a) == null) {
            return;
        }
        activity.getWindow().getDecorView().setRenderEffect(null);
    }

    private void l() {
        m();
        setFocusable(true);
        setClippingEnabled(false);
    }

    private void m() {
        CustomScrollView customScrollView = (CustomScrollView) LayoutInflater.from(this.a).inflate(p12.i, (ViewGroup) null, false);
        this.c = customScrollView;
        setContentView(customScrollView);
        this.c.findViewById(c12.n0).setOnClickListener(new View.OnClickListener() { // from class: mv1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                rv1.this.n(view);
            }
        });
        this.d = (LinearLayout) this.c.findViewById(c12.r0);
        this.e = (FrameLayout) this.c.findViewById(c12.P1);
        this.b = new g70();
        RecyclerView recyclerView = (RecyclerView) this.c.findViewById(c12.s3);
        this.f = recyclerView;
        recyclerView.h(new f(this.a, 1));
        this.f.setAdapter(this.b);
        this.b.Z(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        k();
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
        }
        this.c.post(new Runnable() { // from class: pv1
            @Override // java.lang.Runnable
            public final void run() {
                rv1.this.o();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        h(this.e);
        z();
        y();
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(View view, View view2, List list) {
        this.b.S(list);
        t(view, view2);
    }

    private void s() {
        ke1 ke1Var;
        if (this.k != null && (ke1Var = this.j) != null) {
            ke1Var.r().p(this.k);
        }
        j();
        o5.h(this.f, 100);
        B(this.d, -this.l, 100, new dx0() { // from class: lv1
            @Override // defpackage.dx0
            public final void a() {
                rv1.this.p();
            }
        });
    }

    private void t(View view, View view2) {
        this.g = view;
        ViewParent parent = view.getParent();
        if (parent instanceof RecyclerView) {
            this.h = (RecyclerView) parent;
            i();
            float y = view.getY();
            int[] iArr = new int[2];
            this.h.getLocationOnScreen(iArr);
            float f = iArr[1];
            float height = ((View) view.getParent()).getHeight() + f;
            if (view2.getParent() != null) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            this.e.addView(view2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            marginLayoutParams.topMargin = 0;
            view2.setLayoutParams(marginLayoutParams);
            view2.setX(view.getX());
            float f2 = y + f;
            this.d.setY(f2);
            setWidth(view.getWidth());
            this.c.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.h.getHeight(), 1073741824));
            if (this.d.getMeasuredHeight() > height && f2 < 0.0f) {
                this.c.setStartPosition((int) (this.d.getY() - (y - f)));
            }
            this.l = 0.0f;
            float y2 = this.d.getY();
            float y3 = this.d.getY() + this.d.getMeasuredHeight();
            if (this.d.getMeasuredHeight() > height) {
                if (y2 < 0.0f) {
                    this.d.setY(0.0f);
                } else {
                    this.l = -f2;
                }
            } else if (y3 > height) {
                this.l = (height - y3) - view.getContext().getResources().getDimensionPixelSize(p02.g);
            } else if (y2 < 0.0f) {
                this.l = Math.abs(0.0f - y2);
            }
            A(this.d, this.l, 400);
            showAtLocation(this.h, 5, 0, 0);
            view.setVisibility(4);
            w();
            this.c.post(new Runnable() { // from class: ov1
                @Override // java.lang.Runnable
                public final void run() {
                    rv1.this.q();
                }
            });
        }
    }

    private void w() {
        Activity activity;
        RenderEffect createBlurEffect;
        if (Build.VERSION.SDK_INT < 31 || (activity = this.a) == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        createBlurEffect = RenderEffect.createBlurEffect(30.0f, 30.0f, Shader.TileMode.MIRROR);
        decorView.setRenderEffect(createBlurEffect);
    }

    private void x() {
        o5.B(this.f, 200);
    }

    private void y() {
        this.d.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
    }

    private void z() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.c, "scrollY", (int) (this.d.getBottom() - pf1.c()));
        ofInt.setDuration(400L);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.start();
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        s();
    }

    public rv1 u(pq1 pq1Var) {
        this.i = pq1Var;
        return this;
    }

    public void v(final View view, final View view2) {
        p61 a2 = ty2.a(view);
        this.k = a2;
        if (a2 == null) {
            return;
        }
        this.j.u(this.i);
        this.j.r().j(this.k, new yp1() { // from class: nv1
            @Override // defpackage.yp1
            public final void d(Object obj) {
                rv1.this.r(view, view2, (List) obj);
            }
        });
    }
}
