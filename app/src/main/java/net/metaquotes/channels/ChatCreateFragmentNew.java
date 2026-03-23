package net.metaquotes.channels;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import com.google.android.material.tabs.TabLayout;
import defpackage.ax0;
import defpackage.bu1;
import defpackage.c12;
import defpackage.d4;
import defpackage.dx0;
import defpackage.dz;
import defpackage.fe;
import defpackage.ff;
import defpackage.gm1;
import defpackage.h3;
import defpackage.jl1;
import defpackage.jx0;
import defpackage.kt2;
import defpackage.n31;
import defpackage.nx0;
import defpackage.o3;
import defpackage.p12;
import defpackage.pd;
import defpackage.r3;
import defpackage.sx0;
import defpackage.t3;
import defpackage.t92;
import defpackage.tt;
import defpackage.ty1;
import defpackage.u02;
import defpackage.vt;
import defpackage.x12;
import defpackage.yp1;
import defpackage.zd;
import java.util.List;
import net.metaquotes.channels.ChatCreateFragmentNew;
import net.metaquotes.channels.adapters.CustomViewPager;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatCreateFragmentNew extends k1 {
    gm1 L0;
    ax0 M0;
    t92 N0;
    d2 O0;
    n31 P0;
    kt2 Q0;
    k2 R0;
    dz S0;
    private a1 T0;
    private pd U0;
    private zd V0;
    private fe W0;
    private jx0 X0;
    private CustomViewPager Y0;
    private d4 Z0;
    private View a1;
    private t3 b1 = D(new o3(), new h3() { // from class: go
        @Override // defpackage.h3
        public final void a(Object obj) {
            ChatCreateFragmentNew.this.o3((Uri) obj);
        }
    });
    private t3 c1 = D(new r3(), new h3() { // from class: ho
        @Override // defpackage.h3
        public final void a(Object obj) {
            ChatCreateFragmentNew.this.n3((ActivityResult) obj);
        }
    });
    private final ty1 d1 = new ty1() { // from class: io
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            ChatCreateFragmentNew.this.l3(i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.a.values().length];
            a = iArr;
            try {
                iArr[v.a.SEARCH_USERS_LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v.a.CREATE_CHAT_BANNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private enum b {
        CHANNEL,
        GROUP,
        PRIVATE
    }

    private View Y2(b bVar) {
        int ordinal = bVar.ordinal();
        if (ordinal == 0) {
            View inflate = View.inflate(N(), p12.d0, null);
            this.U0 = new pd(N(), H(), inflate, this.O0, this.Q0, this.S0).U(new dx0() { // from class: eo
                @Override // defpackage.dx0
                public final void a() {
                    ChatCreateFragmentNew.this.f3();
                }
            });
            return inflate;
        }
        if (ordinal != 1) {
            View inflate2 = View.inflate(N(), p12.f0, null);
            this.W0 = new fe(N(), inflate2, this.T0);
            return inflate2;
        }
        View inflate3 = View.inflate(N(), p12.e0, null);
        this.V0 = new zd(N(), H(), inflate3, this.O0, this.Q0, this.S0).S(new dx0() { // from class: fo
            @Override // defpackage.dx0
            public final void a() {
                ChatCreateFragmentNew.this.g3();
            }
        });
        return inflate3;
    }

    private void Z2(Uri uri) {
        Bitmap s = d2.s(N(), uri);
        if (s == null) {
            K2(x12.L);
        } else {
            tt g3 = new tt().f3(s).g3(new sx0() { // from class: ko
                @Override // defpackage.sx0
                public final void a(Object obj) {
                    ChatCreateFragmentNew.this.h3((Bitmap) obj);
                }
            });
            g3.B2(M(), g3.J2());
        }
    }

    private void a3() {
        d3();
        e3();
        c3();
        b3();
    }

    private void b3() {
        CustomViewPager customViewPager = (CustomViewPager) s2(c12.W2);
        this.Y0 = customViewPager;
        customViewPager.setSwipeEnabled(false);
        this.Z0 = new d4();
        for (int i = 0; i < b.values().length; i++) {
            this.Z0.t(Y2(b.values()[i]));
        }
        this.Y0.setAdapter(this.Z0);
    }

    private void c3() {
        ((TabLayout) this.a1.findViewById(c12.d4)).h(new nx0() { // from class: co
            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void a(TabLayout.g gVar) {
                mx0.a(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void b(TabLayout.g gVar) {
                mx0.b(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void c(TabLayout.g gVar) {
                mx0.c(this, gVar);
            }

            @Override // defpackage.nx0
            public final void d(TabLayout.g gVar) {
                ChatCreateFragmentNew.this.i3(gVar);
            }
        });
    }

    private void d3() {
        if (this.N0.a()) {
            return;
        }
        new ff(Q1(), R1(), s0()).X(x12.t).O(u02.j).Q(new dx0() { // from class: jo
            @Override // defpackage.dx0
            public final void a() {
                ChatCreateFragmentNew.this.j3();
            }
        });
    }

    private void e3() {
        this.T0 = (a1) new androidx.lifecycle.f0(this).b(a1.class);
        E().a(this.T0);
        this.T0.z().j(t0(), new yp1() { // from class: bo
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatCreateFragmentNew.this.k3((v) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3() {
        p3(this.U0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3() {
        p3(this.V0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(Bitmap bitmap) {
        jx0 jx0Var = this.X0;
        if (jx0Var != null) {
            jx0Var.a(bitmap);
        }
        this.X0 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(TabLayout.g gVar) {
        this.Y0.setCurrentItem(gVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3() {
        this.L0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3(v vVar) {
        int i = a.a[vVar.a.ordinal()];
        if (i == 1) {
            q3((List) vVar.b);
        } else {
            if (i != 2) {
                return;
            }
            K2(x12.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3(int i, int i2, Object obj) {
        if (i == 18) {
            if (obj instanceof ChatDialog) {
                m3((ChatDialog) obj);
                return;
            } else if (-13 == i2) {
                K2(x12.J);
                return;
            } else {
                K2(x12.u);
                return;
            }
        }
        if (i == 16) {
            if (i2 == -9) {
                K2(x12.S);
            }
        } else if (i == 13) {
            if (obj instanceof ChatDialog) {
                m3((ChatDialog) obj);
            } else if (i2 == -9) {
                K2(x12.S);
            }
        }
    }

    private void m3(ChatDialog chatDialog) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        jl1.a aVar = new jl1.a();
        if (this.N0.a()) {
            this.L0.e();
        } else {
            aVar.g(this.M0.b(), false);
        }
        this.L0.b(this.N0.a() ? c12.z0 : c12.v0, c12.M2, bundle, aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(ActivityResult activityResult) {
        if (activityResult.b() != -1 || activityResult.a() == null) {
            return;
        }
        Intent a2 = activityResult.a();
        if (a2.getClipData() != null && a2.getClipData().getItemCount() > 0) {
            Z2(a2.getClipData().getItemAt(0).getUri());
        } else if (a2.getData() != null) {
            Z2(a2.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o3(Uri uri) {
        if (uri != null) {
            Z2(uri);
        }
    }

    private void p3(jx0 jx0Var) {
        this.X0 = jx0Var;
        r3();
    }

    private void q3(List list) {
        this.W0.H(list);
    }

    private void r3() {
        if (o3.a.e()) {
            this.b1.a(new bu1.a().b(o3.c.a).a());
        } else {
            this.c1.a(vt.g("image/*", false));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(p12.p, viewGroup, false);
        this.a1 = inflate;
        return inflate;
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Publisher.subscribe(1020, this.d1);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.d1);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        a3();
    }
}
