package defpackage;

import android.text.Editable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.k;
import androidx.lifecycle.q;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a4;
import defpackage.iy1;
import defpackage.u03;
import net.metaquotes.channels.BR;
import net.metaquotes.channels.ChatTimeSpacer;
import net.metaquotes.channels.Toolbar;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class st0 extends rt0 implements iy1.a, a4.a {
    private static final SparseIntArray g0;
    private final ConstraintLayout a0;
    private final LinearLayout b0;
    private final FrameLayout c0;
    private final View.OnClickListener d0;
    private final u03.b e0;
    private long f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g0 = sparseIntArray;
        sparseIntArray.put(ma2.h3, 6);
        sparseIntArray.put(ma2.i4, 7);
        sparseIntArray.put(ma2.X0, 8);
        sparseIntArray.put(ma2.u0, 9);
        sparseIntArray.put(ma2.l4, 10);
        sparseIntArray.put(ma2.K, 11);
        sparseIntArray.put(ma2.r, 12);
        sparseIntArray.put(ma2.j, 13);
        sparseIntArray.put(ma2.t, 14);
    }

    public st0(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, k.v(dataBindingComponent, view, 15, null, g0));
    }

    private boolean L(q qVar, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.f0 |= 2;
        }
        return true;
    }

    private boolean M(q qVar, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.f0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.k
    public boolean G(int i, Object obj) {
        if (BR.vm != i) {
            return false;
        }
        N((f00) obj);
        return true;
    }

    public void K() {
        synchronized (this) {
            this.f0 = 8L;
        }
        C();
    }

    public void N(f00 f00Var) {
        this.Z = f00Var;
        synchronized (this) {
            this.f0 |= 4;
        }
        e(BR.vm);
        super.C();
    }

    @Override // a4.a
    public final void b(int i, Editable editable) {
        f00 f00Var = this.Z;
        if (f00Var == null || editable == null) {
            return;
        }
        editable.toString();
        f00Var.r(editable.toString());
    }

    @Override // iy1.a
    public final void c(int i, View view) {
        f00 f00Var = this.Z;
        if (f00Var != null) {
            f00Var.p();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // androidx.databinding.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void l() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f0     // Catch: java.lang.Throwable -> L8f
            r2 = 0
            r14.f0 = r2     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L8f
            f00 r4 = r14.Z
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            r11 = 0
            if (r5 == 0) goto L63
            long r12 = r0 & r8
            int r5 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r5 == 0) goto L31
            if (r4 == 0) goto L24
            androidx.lifecycle.q r5 = r4.l()
            goto L25
        L24:
            r5 = r11
        L25:
            r14.I(r10, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.f()
            java.lang.String r5 = (java.lang.String) r5
            goto L32
        L31:
            r5 = r11
        L32:
            long r12 = r0 & r6
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L64
            if (r4 == 0) goto L3f
            androidx.lifecycle.q r4 = r4.n()
            goto L40
        L3f:
            r4 = r11
        L40:
            r13 = 1
            r14.I(r13, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.f()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L4e
        L4d:
            r4 = r11
        L4e:
            boolean r4 = androidx.databinding.k.D(r4)
            if (r12 == 0) goto L5d
            if (r4 == 0) goto L5a
            r12 = 32
        L58:
            long r0 = r0 | r12
            goto L5d
        L5a:
            r12 = 16
            goto L58
        L5d:
            if (r4 == 0) goto L60
            goto L64
        L60:
            r10 = 8
            goto L64
        L63:
            r5 = r11
        L64:
            long r6 = r6 & r0
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L6e
            androidx.recyclerview.widget.RecyclerView r4 = r14.O
            r4.setVisibility(r10)
        L6e:
            long r6 = r0 & r8
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L79
            android.widget.EditText r4 = r14.U
            defpackage.u03.b(r4, r5)
        L79:
            r4 = 8
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L8e
            android.widget.EditText r0 = r14.U
            u03$b r1 = r14.e0
            defpackage.u03.c(r0, r11, r11, r1, r11)
            android.widget.ImageButton r0 = r14.W
            android.view.View$OnClickListener r1 = r14.d0
            r0.setOnClickListener(r1)
        L8e:
            return
        L8f:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L8f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st0.l():void");
    }

    @Override // androidx.databinding.k
    public boolean r() {
        synchronized (this) {
            try {
                return this.f0 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.k
    protected boolean y(int i, Object obj, int i2) {
        if (i == 0) {
            return M((q) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return L((q) obj, i2);
    }

    private st0(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageButton) objArr[13], (RecyclerView) objArr[3], (LinearLayout) objArr[12], (View) objArr[14], (Button) objArr[11], (RecyclerView) objArr[9], (LinearLayout) objArr[8], (EditText) objArr[4], (View) objArr[6], (ImageButton) objArr[5], (Toolbar) objArr[7], (ChatTimeSpacer) objArr[10]);
        this.f0 = -1L;
        this.O.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.a0 = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.b0 = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[2];
        this.c0 = frameLayout;
        frameLayout.setTag(null);
        this.U.setTag(null);
        this.W.setTag(null);
        F(view);
        this.d0 = new iy1(this, 2);
        this.e0 = new a4(this, 1);
        K();
    }
}
