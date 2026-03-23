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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class w30 extends Dialog implements p61, fq1, u82 {
    private n m;
    private final r82 n;
    private final dq1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(Context context, int i) {
        super(context, i);
        v11.e(context, "context");
        this.n = r82.c.b(this);
        this.o = new dq1(new Runnable() { // from class: v30
            @Override // java.lang.Runnable
            public final void run() {
                w30.f(w30.this);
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
    public static final void f(w30 w30Var) {
        v11.e(w30Var, "this$0");
        super.onBackPressed();
    }

    @Override // defpackage.p61
    public i E() {
        return c();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v11.e(view, "view");
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.fq1
    public final dq1 b() {
        return this.o;
    }

    public void e() {
        Window window = getWindow();
        v11.b(window);
        View decorView = window.getDecorView();
        v11.d(decorView, "window!!.decorView");
        ty2.b(decorView, this);
        Window window2 = getWindow();
        v11.b(window2);
        View decorView2 = window2.getDecorView();
        v11.d(decorView2, "window!!.decorView");
        uy2.a(decorView2, this);
        Window window3 = getWindow();
        v11.b(window3);
        View decorView3 = window3.getDecorView();
        v11.d(decorView3, "window!!.decorView");
        vy2.a(decorView3, this);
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
            dq1 dq1Var = this.o;
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            v11.d(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            dq1Var.n(onBackInvokedDispatcher);
        }
        this.n.d(bundle);
        c().i(i.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        v11.d(onSaveInstanceState, "super.onSaveInstanceState()");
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

    @Override // defpackage.u82
    public p82 u() {
        return this.n.b();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        v11.e(view, "view");
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v11.e(view, "view");
        e();
        super.setContentView(view, layoutParams);
    }
}
