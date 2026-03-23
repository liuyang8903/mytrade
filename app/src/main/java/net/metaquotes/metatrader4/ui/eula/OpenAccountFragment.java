package net.metaquotes.metatrader4.ui.eula;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.v;
import defpackage.b61;
import defpackage.bo1;
import defpackage.br1;
import defpackage.e62;
import defpackage.fy2;
import defpackage.g52;
import defpackage.gy2;
import defpackage.i33;
import defpackage.jr0;
import defpackage.l4;
import defpackage.l80;
import defpackage.mk2;
import defpackage.mn1;
import defpackage.n70;
import defpackage.oh;
import defpackage.oh2;
import defpackage.p61;
import defpackage.q50;
import defpackage.q61;
import defpackage.qi2;
import defpackage.qu2;
import defpackage.re2;
import defpackage.s32;
import defpackage.t51;
import defpackage.u41;
import defpackage.v11;
import defpackage.vn0;
import defpackage.w11;
import defpackage.w51;
import defpackage.wn0;
import defpackage.wq0;
import defpackage.yi2;
import defpackage.yy2;
import defpackage.z23;
import defpackage.z41;
import defpackage.z80;
import defpackage.zr0;
import java.util.Arrays;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.ServersListFragment;
import net.metaquotes.metatrader4.ui.eula.OpenAccountFragment;
import net.metaquotes.metatrader4.ui.eula.d;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class OpenAccountFragment extends net.metaquotes.metatrader4.ui.eula.c {
    private ViewFlipper K0;
    private TextView L0;
    private TextView M0;
    private TextView N0;
    private View O0;
    public e62 P0;
    private final t51 Q0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends Dialog {
        a(Context context) {
            super(context);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            OpenAccountFragment.this.O2().r();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ OpenAccountFragment s;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$a, reason: collision with other inner class name */
            static final class C0153a extends mk2 implements zr0 {
                int q;
                final /* synthetic */ OpenAccountFragment r;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$a$a, reason: collision with other inner class name */
                static final class C0154a implements wn0 {
                    final /* synthetic */ OpenAccountFragment m;

                    C0154a(OpenAccountFragment openAccountFragment) {
                        this.m = openAccountFragment;
                    }

                    @Override // defpackage.wn0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(ServerRecord serverRecord, n70 n70Var) {
                        this.m.W2(serverRecord);
                        return qu2.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0153a(OpenAccountFragment openAccountFragment, n70 n70Var) {
                    super(2, n70Var);
                    this.r = openAccountFragment;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0153a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0153a(this.r, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        oh2 t = this.r.O2().t();
                        C0154a c0154a = new C0154a(this.r);
                        this.q = 1;
                        if (t.b(c0154a, this) == c) {
                            return c;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g52.b(obj);
                    }
                    throw new u41();
                }
            }

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$b, reason: collision with other inner class name */
            static final class C0155b extends mk2 implements zr0 {
                int q;
                final /* synthetic */ OpenAccountFragment r;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$b$a, reason: collision with other inner class name */
                static final class C0156a implements wn0 {
                    final /* synthetic */ OpenAccountFragment m;

                    C0156a(OpenAccountFragment openAccountFragment) {
                        this.m = openAccountFragment;
                    }

                    @Override // defpackage.wn0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(d.a aVar, n70 n70Var) {
                        this.m.P2(aVar);
                        return qu2.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0155b(OpenAccountFragment openAccountFragment, n70 n70Var) {
                    super(2, n70Var);
                    this.r = openAccountFragment;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0155b) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0155b(this.r, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        re2 s = this.r.O2().s();
                        C0156a c0156a = new C0156a(this.r);
                        this.q = 1;
                        if (s.b(c0156a, this) == c) {
                            return c;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g52.b(obj);
                    }
                    throw new u41();
                }
            }

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            static final class c extends mk2 implements zr0 {
                int q;
                final /* synthetic */ OpenAccountFragment r;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$c$a, reason: collision with other inner class name */
                static final class C0157a implements wn0 {
                    final /* synthetic */ OpenAccountFragment m;

                    C0157a(OpenAccountFragment openAccountFragment) {
                        this.m = openAccountFragment;
                    }

                    @Override // defpackage.wn0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(z23 z23Var, n70 n70Var) {
                        this.m.O2().w();
                        return qu2.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(OpenAccountFragment openAccountFragment, n70 n70Var) {
                    super(2, n70Var);
                    this.r = openAccountFragment;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((c) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new c(this.r, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        vn0 M2 = this.r.M2();
                        C0157a c0157a = new C0157a(this.r);
                        this.q = 1;
                        if (M2.b(c0157a, this) == c) {
                            return c;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g52.b(obj);
                    }
                    return qu2.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(OpenAccountFragment openAccountFragment, n70 n70Var) {
                super(2, n70Var);
                this.s = openAccountFragment;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                a aVar = new a(this.s, n70Var);
                aVar.r = obj;
                return aVar;
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                l80 l80Var = (l80) this.r;
                w11.c();
                if (this.q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
                oh.b(l80Var, null, null, new C0153a(this.s, null), 3, null);
                oh.b(l80Var, null, null, new C0155b(this.s, null), 3, null);
                oh.b(l80Var, null, null, new c(this.s, null), 3, null);
                return qu2.a;
            }
        }

        b(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return OpenAccountFragment.this.new b(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                p61 t0 = OpenAccountFragment.this.t0();
                v11.d(t0, "getViewLifecycleOwner(...)");
                i.b bVar = i.b.p;
                a aVar = new a(OpenAccountFragment.this, null);
                this.q = 1;
                if (v.a(t0, bVar, aVar, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends z41 implements jr0 {
        final /* synthetic */ Fragment n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.n = fragment;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment b() {
            return this.n;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d extends z41 implements jr0 {
        final /* synthetic */ jr0 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(jr0 jr0Var) {
            super(0);
            this.n = jr0Var;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final gy2 b() {
            return (gy2) this.n.b();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e extends z41 implements jr0 {
        final /* synthetic */ t51 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(t51 t51Var) {
            super(0);
            this.n = t51Var;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final fy2 b() {
            gy2 c;
            c = wq0.c(this.n);
            return c.r();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f extends z41 implements jr0 {
        final /* synthetic */ jr0 n;
        final /* synthetic */ t51 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(jr0 jr0Var, t51 t51Var) {
            super(0);
            this.n = jr0Var;
            this.o = t51Var;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z80 b() {
            gy2 c;
            z80 z80Var;
            jr0 jr0Var = this.n;
            if (jr0Var != null && (z80Var = (z80) jr0Var.b()) != null) {
                return z80Var;
            }
            c = wq0.c(this.o);
            androidx.lifecycle.g gVar = c instanceof androidx.lifecycle.g ? (androidx.lifecycle.g) c : null;
            return gVar != null ? gVar.j() : z80.b.c;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class g extends z41 implements jr0 {
        final /* synthetic */ Fragment n;
        final /* synthetic */ t51 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, t51 t51Var) {
            super(0);
            this.n = fragment;
            this.o = t51Var;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c b() {
            gy2 c;
            f0.c i;
            c = wq0.c(this.o);
            androidx.lifecycle.g gVar = c instanceof androidx.lifecycle.g ? (androidx.lifecycle.g) c : null;
            if (gVar != null && (i = gVar.i()) != null) {
                return i;
            }
            f0.c i2 = this.n.i();
            v11.d(i2, "defaultViewModelProviderFactory");
            return i2;
        }
    }

    public OpenAccountFragment() {
        t51 b2 = w51.b(b61.o, new d(new c(this)));
        this.Q0 = wq0.b(this, s32.b(net.metaquotes.metatrader4.ui.eula.d.class), new e(b2), new f(null, b2), new g(this, b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final vn0 M2() {
        i33.a aVar = i33.a;
        Context R1 = R1();
        v11.d(R1, "requireContext(...)");
        i33 a2 = aVar.a(R1);
        br1 br1Var = (br1) ((br1.a) new br1.a(CheckCampaignWorker.class).i(new q50.a().b(mn1.CONNECTED).a())).a();
        a2.c(br1Var);
        return a2.f(br1Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P2(d.a aVar) {
        if (aVar instanceof d.a.C0158a) {
            T2();
        } else {
            if (!(aVar instanceof d.a.b)) {
                throw new bo1();
            }
            V2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(OpenAccountFragment openAccountFragment, View view) {
        openAccountFragment.O2().r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(OpenAccountFragment openAccountFragment, View view) {
        openAccountFragment.U2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(OpenAccountFragment openAccountFragment, View view) {
        openAccountFragment.O2().x();
    }

    private final void T2() {
        n2();
        l4.O2(Q1());
    }

    private final void U2() {
        String v = O2().v();
        if (v == null) {
            return;
        }
        yy2.a(Q1(), v);
    }

    private final void V2() {
        t();
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W2(ServerRecord serverRecord) {
        View view = this.O0;
        if (view != null) {
            view.setEnabled(serverRecord != null);
        }
        if (serverRecord == null) {
            return;
        }
        TextView textView = this.L0;
        if (textView != null) {
            textView.setText(serverRecord.n);
        }
        TextView textView2 = this.M0;
        if (textView2 != null) {
            textView2.setText(serverRecord.s);
        }
        TextView textView3 = this.M0;
        if (textView3 != null) {
            String str = serverRecord.s;
            textView3.setVisibility((str == null || yi2.O(str)) ? 8 : 0);
        }
        ViewFlipper viewFlipper = this.K0;
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(1);
        }
        TextView textView4 = this.N0;
        if (textView4 != null) {
            qi2 qi2Var = qi2.a;
            String o0 = o0(R.string.eula_descr_main);
            v11.d(o0, "getString(...)");
            String format = String.format(o0, Arrays.copyOf(new Object[]{serverRecord.n}, 1));
            v11.d(format, "format(...)");
            textView4.setText(yi2.x(format, "..", ".", false, 4, null));
        }
    }

    private final void t() {
        ServersListFragment.U2(N2());
    }

    public final e62 N2() {
        e62 e62Var = this.P0;
        if (e62Var != null) {
            return e62Var;
        }
        v11.r("router");
        return null;
    }

    public final net.metaquotes.metatrader4.ui.eula.d O2() {
        return (net.metaquotes.metatrader4.ui.eula.d) this.Q0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v11.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_open_account, viewGroup, false);
        v11.d(inflate, "inflate(...)");
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
        super.n1(view, bundle);
        this.K0 = (ViewFlipper) view.findViewById(R.id.view_flipper);
        this.L0 = (TextView) view.findViewById(R.id.company_name);
        this.M0 = (TextView) view.findViewById(R.id.company_site);
        TextView textView = (TextView) view.findViewById(R.id.tv_descr_main);
        this.N0 = textView;
        if (textView != null) {
            qi2 qi2Var = qi2.a;
            String o0 = o0(R.string.eula_descr_main);
            v11.d(o0, "getString(...)");
            String format = String.format(o0, Arrays.copyOf(new Object[]{"?"}, 1));
            v11.d(format, "format(...)");
            textView.setText(format);
        }
        view.findViewById(R.id.button_cancel).setOnClickListener(new View.OnClickListener() { // from class: dr1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OpenAccountFragment.Q2(OpenAccountFragment.this, view2);
            }
        });
        TextView textView2 = this.M0;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: er1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OpenAccountFragment.R2(OpenAccountFragment.this, view2);
                }
            });
        }
        View findViewById = view.findViewById(R.id.submit_button);
        this.O0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: fr1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OpenAccountFragment.S2(OpenAccountFragment.this, view2);
                }
            });
        }
        p61 t0 = t0();
        v11.d(t0, "getViewLifecycleOwner(...)");
        oh.b(q61.a(t0), null, null, new b(null), 3, null);
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        a aVar = new a(R1());
        aVar.requestWindowFeature(1);
        aVar.setCanceledOnTouchOutside(false);
        aVar.setCancelable(false);
        Window window = aVar.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return aVar;
    }
}
