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
import defpackage.a3;
import defpackage.e21;
import defpackage.e82;
import defpackage.ea2;
import defpackage.h22;
import defpackage.h3;
import defpackage.h81;
import defpackage.hb2;
import defpackage.he;
import defpackage.k3;
import defpackage.lu;
import defpackage.m11;
import defpackage.m3;
import defpackage.ma2;
import defpackage.ne;
import defpackage.nu;
import defpackage.of;
import defpackage.p11;
import defpackage.pk2;
import defpackage.rr1;
import defpackage.s63;
import defpackage.ss1;
import defpackage.v11;
import defpackage.vz;
import defpackage.x3;
import defpackage.xd;
import defpackage.z11;
import defpackage.za2;
import defpackage.zx1;
import java.util.List;
import net.metaquotes.channels.ChatCreateFragmentNew;
import net.metaquotes.channels.adapters.CustomViewPager;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatCreateFragmentNew extends l1 {
    ss1 L0;
    m11 M0;
    pk2 N0;
    e2 O0;
    h81 P0;
    s63 Q0;
    k2 R0;
    vz S0;
    private a1 T0;
    private xd U0;
    private he V0;
    private ne W0;
    private v11 X0;
    private CustomViewPager Y0;
    private x3 Z0;
    private View a1;
    private m3 b1 = F(new h3(), new a3() { // from class: yo
        @Override // defpackage.a3
        public final void a(Object obj) {
            ChatCreateFragmentNew.this.q3((Uri) obj);
        }
    });
    private m3 c1 = F(new k3(), new a3() { // from class: zo
        @Override // defpackage.a3
        public final void a(Object obj) {
            ChatCreateFragmentNew.this.p3((ActivityResult) obj);
        }
    });
    private final e82 d1 = new e82() { // from class: ap
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            ChatCreateFragmentNew.this.n3(i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private enum b {
        CHANNEL,
        GROUP,
        PRIVATE
    }

    private View a3(b bVar) {
        int ordinal = bVar.ordinal();
        if (ordinal == 0) {
            View inflate = View.inflate(N(), za2.c0, null);
            this.U0 = new xd(N(), H(), inflate, this.O0, this.Q0, this.S0).U(new p11() { // from class: wo
                @Override // defpackage.p11
                public final void a() {
                    ChatCreateFragmentNew.this.h3();
                }
            });
            return inflate;
        }
        if (ordinal != 1) {
            View inflate2 = View.inflate(N(), za2.e0, null);
            this.W0 = new ne(N(), inflate2, this.T0);
            return inflate2;
        }
        View inflate3 = View.inflate(N(), za2.d0, null);
        this.V0 = new he(N(), H(), inflate3, this.O0, this.Q0, this.S0).S(new p11() { // from class: xo
            @Override // defpackage.p11
            public final void a() {
                ChatCreateFragmentNew.this.i3();
            }
        });
        return inflate3;
    }

    private void b3(Uri uri) {
        Bitmap s = e2.s(N(), uri);
        if (s == null) {
            M2(hb2.L);
        } else {
            lu f3 = new lu().e3(s).f3(new e21() { // from class: cp
                @Override // defpackage.e21
                public final void a(Object obj) {
                    ChatCreateFragmentNew.this.j3((Bitmap) obj);
                }
            });
            f3.A2(M(), f3.I2());
        }
    }

    private void c3() {
        f3();
        g3();
        e3();
        d3();
    }

    private void d3() {
        CustomViewPager customViewPager = (CustomViewPager) t2(ma2.R2);
        this.Y0 = customViewPager;
        customViewPager.setSwipeEnabled(false);
        this.Z0 = new x3();
        for (int i = 0; i < b.values().length; i++) {
            this.Z0.t(a3(b.values()[i]));
        }
        this.Y0.setAdapter(this.Z0);
    }

    private void e3() {
        ((TabLayout) this.a1.findViewById(ma2.X3)).h(new z11() { // from class: vo
            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void a(TabLayout.g gVar) {
                y11.a(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void b(TabLayout.g gVar) {
                y11.b(this, gVar);
            }

            @Override // com.google.android.material.tabs.TabLayout.c
            public /* synthetic */ void c(TabLayout.g gVar) {
                y11.c(this, gVar);
            }

            @Override // defpackage.z11
            public final void d(TabLayout.g gVar) {
                ChatCreateFragmentNew.this.k3(gVar);
            }
        });
    }

    private void f3() {
        if (this.N0.a()) {
            return;
        }
        new of(Q1(), R1(), s0()).X(hb2.t).O(ea2.j).Q(new p11() { // from class: bp
            @Override // defpackage.p11
            public final void a() {
                ChatCreateFragmentNew.this.l3();
            }
        });
    }

    private void g3() {
        a1 a1Var = (a1) new androidx.lifecycle.f0(this).b(a1.class);
        this.T0 = a1Var;
        a1Var.s().j(t0(), new zx1() { // from class: uo
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatCreateFragmentNew.this.m3((v) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3() {
        r3(this.U0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3() {
        r3(this.V0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j3(Bitmap bitmap) {
        v11 v11Var = this.X0;
        if (v11Var != null) {
            v11Var.a(bitmap);
        }
        this.X0 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3(TabLayout.g gVar) {
        this.Y0.setCurrentItem(gVar.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3() {
        this.L0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3(v vVar) {
        int i = a.a[vVar.a.ordinal()];
        if (i == 1) {
            s3((List) vVar.b);
        } else {
            if (i != 2) {
                return;
            }
            M2(hb2.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n3(int i, int i2, Object obj) {
        if (i == 18) {
            if (obj instanceof ChatDialog) {
                o3((ChatDialog) obj);
                return;
            } else if (-13 == i2) {
                M2(hb2.J);
                return;
            } else {
                M2(hb2.u);
                return;
            }
        }
        if (i == 16) {
            if (i2 == -9) {
                M2(hb2.S);
            }
        } else if (i == 13) {
            if (obj instanceof ChatDialog) {
                o3((ChatDialog) obj);
            } else if (i2 == -9) {
                M2(hb2.S);
            }
        }
    }

    private void o3(ChatDialog chatDialog) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        rr1.a aVar = new rr1.a();
        if (this.N0.a()) {
            this.L0.e();
        } else {
            aVar.g(this.M0.b(), false);
        }
        this.L0.b(this.N0.a() ? ma2.w0 : ma2.s0, ma2.H2, bundle, aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3(ActivityResult activityResult) {
        if (activityResult.b() != -1 || activityResult.a() == null) {
            return;
        }
        Intent a2 = activityResult.a();
        if (a2.getClipData() != null && a2.getClipData().getItemCount() > 0) {
            b3(a2.getClipData().getItemAt(0).getUri());
        } else if (a2.getData() != null) {
            b3(a2.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3(Uri uri) {
        if (uri != null) {
            b3(uri);
        }
    }

    private void r3(v11 v11Var) {
        this.X0 = v11Var;
        t3();
    }

    private void s3(List list) {
        this.W0.H(list);
    }

    private void t3() {
        if (h3.a.e()) {
            this.b1.a(new h22.a().b(h3.c.a).a());
        } else {
            this.c1.a(nu.g("image/*", false));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(za2.p, viewGroup, false);
        this.a1 = inflate;
        return inflate;
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Publisher.subscribe(1020, this.d1);
        this.T0.G();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.d1);
        this.T0.H();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        c3();
    }
}
