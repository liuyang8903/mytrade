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
import defpackage.a3;
import defpackage.av;
import defpackage.b22;
import defpackage.e82;
import defpackage.f00;
import defpackage.gk1;
import defpackage.i3;
import defpackage.m3;
import defpackage.ma2;
import defpackage.nb0;
import defpackage.p5;
import defpackage.st1;
import defpackage.za2;
import java.util.ArrayList;
import java.util.Map;
import net.metaquotes.channels.l;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class l extends h1 {
    private boolean P0;
    protected RecyclerView Q0;
    private ChatTimeSpacer R0;
    private View S0;
    private ImageButton T0;
    private TextView U0;
    private View V0;
    protected int W0;
    protected f00 X0;
    protected gk1 Y0;
    private final m3 Z0;
    e2 a1;
    b22 b1;
    st1 c1;
    private final RecyclerView.t d1;
    private final e82 e1;
    private final e82 f1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
            av l3 = l.this.l3();
            if (l.this.S0 == null || l3 == null) {
                return;
            }
            l.this.y3();
            int k3 = l.this.k3(recyclerView);
            int i3 = l.this.i3(recyclerView);
            int i4 = k3 - i3;
            boolean z = k3 == l3.a() - 1;
            l.this.r3(i3, k3);
            l.this.v3(!z);
            if (z) {
                l.this.h3();
            }
            if (i4 + i3 >= l3.a()) {
                l.this.p3();
            }
            if (i3 <= 1) {
                l.this.o3();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements e82 {
        b() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            l.this.u3();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements e82 {
        c() {
        }

        @Override // defpackage.e82
        public void a(int i, int i2, Object obj) {
            if (i == 25) {
                l.this.u3();
            }
        }
    }

    public l() {
        super(2);
        this.P0 = false;
        this.W0 = 0;
        this.Z0 = F(new i3(), new a3() { // from class: dc
            @Override // defpackage.a3
            public final void a(Object obj) {
                l.a3((Map) obj);
            }
        });
        this.d1 = new a();
        this.e1 = new b();
        this.f1 = new c();
    }

    private void g3() {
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
    public int i3(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).f2();
        }
        return -1;
    }

    private int j3(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).g2();
        }
        return -1;
    }

    private void t3() {
        av l3;
        if (this.Q0 == null || (l3 = l3()) == null) {
            return;
        }
        this.Q0.m1(l3.a() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v3(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.S0.getScaleX() == 0.0f;
        if (!z && this.S0.getScaleX() > 0.8f) {
            z2 = true;
        }
        if (z3) {
            p5.A(this.S0);
        } else if (z2) {
            p5.C(this.S0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3() {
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
        this.X0 = (f00) new androidx.lifecycle.f0(this).b(f00.class);
        this.Y0 = (gk1) new androidx.lifecycle.f0(this).b(gk1.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        androidx.databinding.k d = nb0.d(layoutInflater, za2.l, viewGroup, false);
        d.E(this);
        d.G(BR.vm, this.X0);
        return d.p();
    }

    @Override // net.metaquotes.channels.p
    protected boolean V2() {
        return false;
    }

    protected void h3() {
        s3(this.W0);
    }

    protected int k3(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).i2();
        }
        return -1;
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Publisher.subscribe(1030, this.e1);
        Publisher.subscribe(1020, this.f1);
        u3();
    }

    protected abstract av l3();

    @Override // net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.f1);
        Publisher.unsubscribe(1030, this.e1);
    }

    protected final boolean m3() {
        return this.P0;
    }

    @Override // net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(ma2.u0);
        this.Q0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.l(this.d1);
        }
        this.R0 = (ChatTimeSpacer) view.findViewById(ma2.l4);
        this.S0 = view.findViewById(ma2.g1);
        this.T0 = (ImageButton) view.findViewById(ma2.h1);
        this.U0 = (TextView) view.findViewById(ma2.q4);
        this.V0 = view.findViewById(ma2.X0);
        ImageButton imageButton = this.T0;
        if (imageButton != null) {
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: net.metaquotes.channels.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    l.this.q3(view2);
                }
            });
        }
        s3(this.W0);
        g3();
    }

    protected void n3(int i) {
        av l3;
        if (i < 0) {
            i = 0;
        }
        this.W0 += i;
        if (this.Q0 != null && (l3 = l3()) != null && j3(this.Q0) + i >= l3.a()) {
            s3(0);
        }
        s3(this.W0);
    }

    protected void q3(View view) {
        if (view.getScaleX() == 1.0f) {
            t3();
        }
    }

    protected void s3(int i) {
        TextView textView = this.U0;
        if (textView == null || this.S0 == null) {
            return;
        }
        textView.setText(String.valueOf(i));
        this.U0.setVisibility(i > 0 ? 0 : 8);
    }

    protected void u3() {
        this.P0 = this.a1.K0() == 1 && this.c1.a();
    }

    protected void w3(int i, boolean z, long j) {
        av l3;
        if (this.Q0 == null || (l3 = l3()) == null) {
            return;
        }
        int j3 = j3(this.Q0);
        if (i == 6) {
            int a2 = l3.a();
            l3.d();
            int a3 = l3.a() - a2;
            if (z) {
                this.Q0.m1(l3.a() - 1);
            } else if (j3 + a3 >= a2) {
                t3();
            }
        } else if (i == 4) {
            l3.d();
        } else if (i == 5) {
            l3.d();
        }
        View view = this.V0;
        if (view != null) {
            view.setVisibility(l3.a() > 0 ? 8 : 0);
        }
    }

    protected void x3() {
        View view;
        av l3 = l3();
        if (l3 == null || (view = this.V0) == null) {
            return;
        }
        view.setVisibility(l3.a() > 0 ? 8 : 0);
    }

    protected void o3() {
    }

    protected void p3() {
    }

    public static /* synthetic */ void a3(Map map) {
    }

    protected void r3(int i, int i2) {
    }
}
