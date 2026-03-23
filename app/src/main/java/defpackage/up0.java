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
import defpackage.g4;
import defpackage.hq1;
import defpackage.qo2;
import net.metaquotes.channels.BR;
import net.metaquotes.channels.ChatTimeSpacer;
import net.metaquotes.channels.Toolbar;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class up0 extends tp0 implements hq1.a, g4.a {
    private static final SparseIntArray g0;
    private final ConstraintLayout a0;
    private final LinearLayout b0;
    private final FrameLayout c0;
    private final View.OnClickListener d0;
    private final qo2.b e0;
    private long f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g0 = sparseIntArray;
        sparseIntArray.put(c12.m3, 6);
        sparseIntArray.put(c12.o4, 7);
        sparseIntArray.put(c12.c1, 8);
        sparseIntArray.put(c12.x0, 9);
        sparseIntArray.put(c12.r4, 10);
        sparseIntArray.put(c12.N, 11);
        sparseIntArray.put(c12.r, 12);
        sparseIntArray.put(c12.j, 13);
        sparseIntArray.put(c12.u, 14);
    }

    public up0(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, k.x(dataBindingComponent, view, 15, null, g0));
    }

    private boolean O(q qVar, int i) {
        if (i != BR._all) {
            return false;
        }
        synchronized (this) {
            this.f0 |= 2;
        }
        return true;
    }

    private boolean Q(q qVar, int i) {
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
        R((nz) obj);
        return true;
    }

    public void N() {
        synchronized (this) {
            this.f0 = 8L;
        }
        C();
    }

    public void R(nz nzVar) {
        this.Z = nzVar;
        synchronized (this) {
            this.f0 |= 4;
        }
        f(BR.vm);
        super.C();
    }

    @Override // g4.a
    public final void b(int i, Editable editable) {
        nz nzVar = this.Z;
        if (nzVar == null || editable == null) {
            return;
        }
        editable.toString();
        nzVar.y(editable.toString());
    }

    @Override // hq1.a
    public final void c(int i, View view) {
        nz nzVar = this.Z;
        if (nzVar != null) {
            nzVar.w();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    @Override // androidx.databinding.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m() {
        /*
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f0     // Catch: java.lang.Throwable -> L8f
            r2 = 0
            r15.f0 = r2     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L8f
            nz r4 = r15.Z
            r5 = 15
            long r5 = r5 & r0
            r7 = 14
            r9 = 13
            r11 = 0
            r12 = 0
            int r13 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r13 == 0) goto L63
            long r5 = r0 & r9
            int r13 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r13 == 0) goto L31
            if (r4 == 0) goto L24
            androidx.lifecycle.q r5 = r4.s()
            goto L25
        L24:
            r5 = r12
        L25:
            r15.J(r11, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.f()
            java.lang.String r5 = (java.lang.String) r5
            goto L32
        L31:
            r5 = r12
        L32:
            long r13 = r0 & r7
            int r6 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r6 == 0) goto L64
            if (r4 == 0) goto L3f
            androidx.lifecycle.q r4 = r4.u()
            goto L40
        L3f:
            r4 = r12
        L40:
            r13 = 1
            r15.J(r13, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.f()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L4e
        L4d:
            r4 = r12
        L4e:
            boolean r4 = androidx.databinding.k.D(r4)
            if (r6 == 0) goto L5d
            if (r4 == 0) goto L5a
            r13 = 32
        L58:
            long r0 = r0 | r13
            goto L5d
        L5a:
            r13 = 16
            goto L58
        L5d:
            if (r4 == 0) goto L60
            goto L64
        L60:
            r11 = 8
            goto L64
        L63:
            r5 = r12
        L64:
            long r7 = r7 & r0
            int r4 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r4 == 0) goto L6e
            androidx.recyclerview.widget.RecyclerView r4 = r15.O
            r4.setVisibility(r11)
        L6e:
            long r6 = r0 & r9
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L79
            android.widget.EditText r4 = r15.U
            defpackage.qo2.b(r4, r5)
        L79:
            r4 = 8
            long r0 = r0 & r4
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L8e
            android.widget.EditText r0 = r15.U
            qo2$b r1 = r15.e0
            defpackage.qo2.c(r0, r12, r12, r1, r12)
            android.widget.ImageButton r0 = r15.W
            android.view.View$OnClickListener r1 = r15.d0
            r0.setOnClickListener(r1)
        L8e:
            return
        L8f:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L8f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up0.m():void");
    }

    @Override // androidx.databinding.k
    public boolean u() {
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
            return Q((q) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return O((q) obj, i2);
    }

    private up0(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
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
        this.d0 = new hq1(this, 2);
        this.e0 = new g4(this, 1);
        N();
    }
}
