package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.i;
import androidx.lifecycle.n;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class u40 extends Dialog implements ob1, gy1, kj2 {
    private n m;
    private final hj2 n;
    private final ey1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u40(Context context, int i) {
        super(context, i);
        k61.e(context, "context");
        this.n = hj2.c.b(this);
        this.o = new ey1(new Runnable() { // from class: t40
            @Override // java.lang.Runnable
            public final void run() {
                u40.f(u40.this);
            }
        });
    }

    private final n c() {
        n nVar = this.m;
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this);
        this.m = nVar2;
        return nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(u40 u40Var) {
        k61.e(u40Var, "this$0");
        super.onBackPressed();
    }

    @Override // defpackage.ob1
    public i G() {
        return c();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k61.e(view, "view");
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.gy1
    public final ey1 b() {
        return this.o;
    }

    public void e() {
        Window window = getWindow();
        k61.b(window);
        View decorView = window.getDecorView();
        k61.d(decorView, "window!!.decorView");
        oc3.b(decorView, this);
        Window window2 = getWindow();
        k61.b(window2);
        View decorView2 = window2.getDecorView();
        k61.d(decorView2, "window!!.decorView");
        pc3.a(decorView2, this);
        Window window3 = getWindow();
        k61.b(window3);
        View decorView3 = window3.getDecorView();
        k61.d(decorView3, "window!!.decorView");
        qc3.a(decorView3, this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.o.k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            ey1 ey1Var = this.o;
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            k61.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            ey1Var.n(onBackInvokedDispatcher);
        }
        this.n.d(bundle);
        c().i(i.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        k61.d(onSaveInstanceState, "super.onSaveInstanceState()");
        this.n.e(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        c().i(i.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        c().i(i.a.ON_DESTROY);
        this.m = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // defpackage.kj2
    public fj2 u() {
        return this.n.b();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        k61.e(view, "view");
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k61.e(view, "view");
        e();
        super.setContentView(view, layoutParams);
    }
}
