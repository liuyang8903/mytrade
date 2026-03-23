package net.metaquotes.channels;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c12;
import defpackage.gn1;
import defpackage.h3;
import defpackage.iu;
import defpackage.ke1;
import defpackage.nz;
import defpackage.o5;
import defpackage.p12;
import defpackage.p3;
import defpackage.t3;
import defpackage.tt1;
import defpackage.ty1;
import defpackage.w90;
import java.util.ArrayList;
import java.util.Map;
import net.metaquotes.channels.l;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l extends g1 {
    private boolean P0;
    protected RecyclerView Q0;
    private ChatTimeSpacer R0;
    private View S0;
    private ImageButton T0;
    private TextView U0;
    private View V0;
    protected int W0;
    protected nz X0;
    protected ke1 Y0;
    private final t3 Z0;
    d2 a1;
    tt1 b1;
    gn1 c1;
    private final RecyclerView.t d1;
    private final ty1 e1;
    private final ty1 f1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends RecyclerView.t {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            if (l.this.R0 == null) {
                return;
            }
            if (i != 0) {
                l.this.R0.animate().alpha(1.0f).setDuration(300L);
            } else {
                l.this.R0.animate().alpha(0.0f).setDuration(300L);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            iu j3 = l.this.j3();
            if (l.this.S0 == null || j3 == null) {
                return;
            }
            l.this.w3();
            int i3 = l.this.i3(recyclerView);
            int g3 = l.this.g3(recyclerView);
            int i4 = i3 - g3;
            boolean z = i3 == j3.a() - 1;
            l.this.p3(g3, i3);
            l.this.t3(!z);
            if (z) {
                l.this.f3();
            }
            if (i4 + g3 >= j3.a()) {
                l.this.n3();
            }
            if (g3 <= 1) {
                l.this.m3();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements ty1 {
        b() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            l.this.s3();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements ty1 {
        c() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (i == 25) {
                l.this.s3();
            }
        }
    }

    public l() {
        super(2);
        this.P0 = false;
        this.W0 = 0;
        this.Z0 = D(new p3(), new h3() { // from class: zb
            @Override // defpackage.h3
            public final void a(Object obj) {
                l.Y2((Map) obj);
            }
        });
        this.d1 = new a();
        this.e1 = new b();
        this.f1 = new c();
    }

    private void e3() {
        ArrayList arrayList = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i < 33 && !this.b1.d() && !e2("android.permission.WRITE_EXTERNAL_STORAGE")) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (i >= 33 && !this.b1.c() && !e2("android.permission.POST_NOTIFICATIONS")) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.Z0.a((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int g3(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).f2();
        }
        return -1;
    }

    private int h3(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).g2();
        }
        return -1;
    }

    private void r3() {
        iu j3;
        if (this.Q0 == null || (j3 = j3()) == null) {
            return;
        }
        this.Q0.m1(j3.a() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.S0.getScaleX() == 0.0f;
        if (!z && this.S0.getScaleX() > 0.8f) {
            z2 = true;
        }
        if (z3) {
            o5.A(this.S0);
        } else if (z2) {
            o5.C(this.S0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w3() {
        if (this.R0 == null) {
            return;
        }
        RecyclerView recyclerView = this.Q0;
        if (recyclerView == null || recyclerView.getChildCount() == 0) {
            this.R0.setVisibility(4);
            return;
        }
        View childAt = this.Q0.getChildAt(0);
        Object tag = childAt.getTag();
        if (tag instanceof ChatMessage) {
            this.R0.c(((ChatMessage) tag).time);
        } else if (tag instanceof PushMessage) {
            this.R0.c(((PushMessage) tag).getTime());
        }
        if (childAt.getY() < 0.0f) {
            this.R0.setVisibility(0);
        } else {
            this.R0.setVisibility(4);
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        this.X0 = (nz) new androidx.lifecycle.f0(this).b(nz.class);
        this.Y0 = (ke1) new androidx.lifecycle.f0(this).b(ke1.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.databinding.k d = w90.d(layoutInflater, p12.l, viewGroup, false);
        d.E(this);
        d.G(BR.vm, this.X0);
        return d.q();
    }

    @Override // net.metaquotes.channels.p
    protected boolean T2() {
        return false;
    }

    protected void f3() {
        q3(this.W0);
    }

    protected int i3(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).i2();
        }
        return -1;
    }

    protected abstract iu j3();

    protected final boolean k3() {
        return this.P0;
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Publisher.subscribe(1030, this.e1);
        Publisher.subscribe(1020, this.f1);
        s3();
    }

    protected void l3(int i) {
        iu j3;
        if (i < 0) {
            i = 0;
        }
        this.W0 += i;
        if (this.Q0 != null && (j3 = j3()) != null && h3(this.Q0) + i >= j3.a()) {
            q3(0);
        }
        q3(this.W0);
    }

    @Override // net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.f1);
        Publisher.unsubscribe(1030, this.e1);
    }

    @Override // net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(c12.x0);
        this.Q0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.l(this.d1);
        }
        this.R0 = (ChatTimeSpacer) view.findViewById(c12.r4);
        this.S0 = view.findViewById(c12.l1);
        this.T0 = (ImageButton) view.findViewById(c12.m1);
        this.U0 = (TextView) view.findViewById(c12.w4);
        this.V0 = view.findViewById(c12.c1);
        ImageButton imageButton = this.T0;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: net.metaquotes.channels.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    l.this.o3(view2);
                }
            });
        }
        q3(this.W0);
        e3();
    }

    protected void o3(View view) {
        if (view.getScaleX() == 1.0f) {
            r3();
        }
    }

    protected void q3(int i) {
        TextView textView = this.U0;
        if (textView == null || this.S0 == null) {
            return;
        }
        textView.setText(String.valueOf(i));
        this.U0.setVisibility(i > 0 ? 0 : 8);
    }

    protected void s3() {
        this.P0 = this.a1.K0() == 1 && this.c1.a();
    }

    protected void u3(int i, boolean z, long j) {
        iu j3;
        if (this.Q0 == null || (j3 = j3()) == null) {
            return;
        }
        int h3 = h3(this.Q0);
        if (i == 6) {
            int a2 = j3.a();
            j3.d();
            int a3 = j3.a() - a2;
            if (z) {
                this.Q0.m1(j3.a() - 1);
            } else if (h3 + a3 >= a2) {
                r3();
            }
        } else if (i == 4) {
            j3.d();
        } else if (i == 5) {
            j3.d();
        }
        View view = this.V0;
        if (view != null) {
            view.setVisibility(j3.a() > 0 ? 8 : 0);
        }
    }

    protected void v3() {
        View view;
        iu j3 = j3();
        if (j3 == null || (view = this.V0) == null) {
            return;
        }
        view.setVisibility(j3.a() > 0 ? 8 : 0);
    }

    protected void m3() {
    }

    protected void n3() {
    }

    public static /* synthetic */ void Y2(Map map) {
    }

    protected void p3(int i, int i2) {
    }
}
