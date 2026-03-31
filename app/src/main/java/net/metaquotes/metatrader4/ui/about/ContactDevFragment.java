package net.metaquotes.metatrader4.ui.about;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.v;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.ab1;
import defpackage.ag1;
import defpackage.b70;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.c70;
import defpackage.ci;
import defpackage.ff1;
import defpackage.gh;
import defpackage.i80;
import defpackage.k61;
import defpackage.kd2;
import defpackage.l61;
import defpackage.la0;
import defpackage.lt2;
import defpackage.lv0;
import defpackage.nw2;
import defpackage.ob1;
import defpackage.od0;
import defpackage.oh;
import defpackage.or0;
import defpackage.pb1;
import defpackage.qc0;
import defpackage.r91;
import defpackage.ra1;
import defpackage.s80;
import defpackage.up2;
import defpackage.uu0;
import defpackage.va1;
import defpackage.vu2;
import defpackage.w90;
import defpackage.x91;
import defpackage.xb3;
import defpackage.yb3;
import defpackage.yv1;
import defpackage.zh1;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.common.ui.RobotoButton;
import net.metaquotes.common.ui.TextInput;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.about.ContactDevFragment;
import net.metaquotes.metatrader4.ui.about.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ContactDevFragment extends net.metaquotes.metatrader4.ui.about.b {
    public static final a O0 = new a(null);
    private TextView J0;
    private View K0;
    private final ra1 L0;
    private Spinner M0;
    public ag1 N0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private final SpannableString a(int i, String str) {
            int U = vu2.U(str, "{", 0, false, 6, null);
            int U2 = vu2.U(str, "}", 0, false, 6, null) - 1;
            try {
                SpannableString spannableString = new SpannableString(vu2.D(vu2.D(str, "{", "", false, 4, null), "}", "", false, 4, null));
                spannableString.setSpan(new ForegroundColorSpan(i), U, U2, 33);
                return spannableString;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }

        public final void b(TextView textView, int i, String str, View.OnClickListener onClickListener) {
            k61.e(str, "rawString");
            k61.b(textView);
            textView.setText(a(i, str));
            textView.setOnClickListener(onClickListener);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends od0 {
        b() {
        }

        @Override // defpackage.od0
        public void a(String str) {
            k61.e(str, "value");
            ContactDevFragment.this.V2().r(str);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends od0 {
        c() {
        }

        @Override // defpackage.od0
        public void a(String str) {
            k61.e(str, "value");
            ContactDevFragment.this.V2().q(str);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends od0 {
        d() {
        }

        @Override // defpackage.od0
        public void a(String str) {
            k61.e(str, "value");
            ContactDevFragment.this.V2().s(str);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e extends od0 {
        e() {
        }

        @Override // defpackage.od0
        public void a(String str) {
            k61.e(str, "value");
            ContactDevFragment.this.V2().p(str);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class g extends nw2 implements bw0 {
        int n;
        final /* synthetic */ TextInput p;
        final /* synthetic */ TextInput q;
        final /* synthetic */ TextInput r;
        final /* synthetic */ EditText s;
        final /* synthetic */ CheckBox t;
        final /* synthetic */ RobotoButton u;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ ContactDevFragment p;
            final /* synthetic */ TextInput q;
            final /* synthetic */ TextInput r;
            final /* synthetic */ TextInput s;
            final /* synthetic */ EditText t;
            final /* synthetic */ CheckBox u;
            final /* synthetic */ RobotoButton v;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: net.metaquotes.metatrader4.ui.about.ContactDevFragment$g$a$a, reason: collision with other inner class name */
            static final class C0135a extends nw2 implements bw0 {
                int n;
                final /* synthetic */ ContactDevFragment o;
                final /* synthetic */ TextInput p;
                final /* synthetic */ TextInput q;
                final /* synthetic */ TextInput r;
                final /* synthetic */ EditText s;
                final /* synthetic */ CheckBox t;
                final /* synthetic */ RobotoButton u;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: net.metaquotes.metatrader4.ui.about.ContactDevFragment$g$a$a$a, reason: collision with other inner class name */
                static final class C0136a implements or0 {
                    final /* synthetic */ ContactDevFragment m;
                    final /* synthetic */ TextInput n;
                    final /* synthetic */ TextInput o;
                    final /* synthetic */ TextInput p;
                    final /* synthetic */ EditText q;
                    final /* synthetic */ CheckBox r;
                    final /* synthetic */ RobotoButton s;

                    C0136a(ContactDevFragment contactDevFragment, TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton) {
                        this.m = contactDevFragment;
                        this.n = textInput;
                        this.o = textInput2;
                        this.p = textInput3;
                        this.q = editText;
                        this.r = checkBox;
                        this.s = robotoButton;
                    }

                    @Override // defpackage.or0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(a.b bVar, s80 s80Var) {
                        ContactDevFragment contactDevFragment = this.m;
                        TextInput textInput = this.n;
                        k61.b(textInput);
                        contactDevFragment.n3(textInput, bVar.h());
                        ContactDevFragment contactDevFragment2 = this.m;
                        TextInput textInput2 = this.o;
                        k61.b(textInput2);
                        contactDevFragment2.n3(textInput2, bVar.g());
                        ContactDevFragment contactDevFragment3 = this.m;
                        TextInput textInput3 = this.p;
                        k61.b(textInput3);
                        contactDevFragment3.n3(textInput3, bVar.i());
                        ContactDevFragment contactDevFragment4 = this.m;
                        EditText editText = this.q;
                        k61.b(editText);
                        contactDevFragment4.m3(editText, bVar.f());
                        this.r.setChecked(bVar.c());
                        this.s.setEnabled(bVar.d());
                        return b83.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0135a(ContactDevFragment contactDevFragment, TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton, s80 s80Var) {
                    super(2, s80Var);
                    this.o = contactDevFragment;
                    this.p = textInput;
                    this.q = textInput2;
                    this.r = textInput3;
                    this.s = editText;
                    this.t = checkBox;
                    this.u = robotoButton;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0135a(this.o, this.p, this.q, this.r, this.s, this.t, this.u, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        lt2 k = this.o.V2().k();
                        C0136a c0136a = new C0136a(this.o, this.p, this.q, this.r, this.s, this.t, this.u);
                        this.n = 1;
                        if (k.b(c0136a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    throw new r91();
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0135a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            static final class b extends nw2 implements bw0 {
                int n;
                final /* synthetic */ ContactDevFragment o;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: net.metaquotes.metatrader4.ui.about.ContactDevFragment$g$a$b$a, reason: collision with other inner class name */
                static final class C0137a implements or0 {
                    final /* synthetic */ ContactDevFragment m;

                    C0137a(ContactDevFragment contactDevFragment) {
                        this.m = contactDevFragment;
                    }

                    @Override // defpackage.or0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(a.InterfaceC0138a interfaceC0138a, s80 s80Var) {
                        this.m.Y2(interfaceC0138a);
                        return b83.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(ContactDevFragment contactDevFragment, s80 s80Var) {
                    super(2, s80Var);
                    this.o = contactDevFragment;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new b(this.o, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        up2 j = this.o.V2().j();
                        C0137a c0137a = new C0137a(this.o);
                        this.n = 1;
                        if (j.b(c0137a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    throw new r91();
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ContactDevFragment contactDevFragment, TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton, s80 s80Var) {
                super(2, s80Var);
                this.p = contactDevFragment;
                this.q = textInput;
                this.r = textInput2;
                this.s = textInput3;
                this.t = editText;
                this.u = checkBox;
                this.v = robotoButton;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, this.q, this.r, this.s, this.t, this.u, this.v, s80Var);
                aVar.o = obj;
                return aVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                w90 w90Var = (w90) this.o;
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                ci.b(w90Var, null, null, new C0135a(this.p, this.q, this.r, this.s, this.t, this.u, this.v, null), 3, null);
                ci.b(w90Var, null, null, new b(this.p, null), 3, null);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton, s80 s80Var) {
            super(2, s80Var);
            this.p = textInput;
            this.q = textInput2;
            this.r = textInput3;
            this.s = editText;
            this.t = checkBox;
            this.u = robotoButton;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return ContactDevFragment.this.new g(this.p, this.q, this.r, this.s, this.t, this.u, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                ob1 t0 = ContactDevFragment.this.t0();
                k61.d(t0, "getViewLifecycleOwner(...)");
                i.b bVar = i.b.p;
                a aVar = new a(ContactDevFragment.this, this.p, this.q, this.r, this.s, this.t, this.u, null);
                this.n = 1;
                if (v.a(t0, bVar, aVar, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((g) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class h extends x91 implements lv0 {
        final /* synthetic */ Fragment m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment) {
            super(0);
            this.m = fragment;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class i extends x91 implements lv0 {
        final /* synthetic */ lv0 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(lv0 lv0Var) {
            super(0);
            this.m = lv0Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yb3 invoke() {
            return (yb3) this.m.invoke();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class j extends x91 implements lv0 {
        final /* synthetic */ ra1 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ra1 ra1Var) {
            super(0);
            this.m = ra1Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final xb3 invoke() {
            yb3 c;
            c = uu0.c(this.m);
            return c.r();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class k extends x91 implements lv0 {
        final /* synthetic */ lv0 m;
        final /* synthetic */ ra1 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(lv0 lv0Var, ra1 ra1Var) {
            super(0);
            this.m = lv0Var;
            this.n = ra1Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final la0 invoke() {
            yb3 c;
            la0 la0Var;
            lv0 lv0Var = this.m;
            if (lv0Var != null && (la0Var = (la0) lv0Var.invoke()) != null) {
                return la0Var;
            }
            c = uu0.c(this.n);
            androidx.lifecycle.g gVar = c instanceof androidx.lifecycle.g ? (androidx.lifecycle.g) c : null;
            return gVar != null ? gVar.j() : la0.b.c;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class l extends x91 implements lv0 {
        final /* synthetic */ Fragment m;
        final /* synthetic */ ra1 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Fragment fragment, ra1 ra1Var) {
            super(0);
            this.m = fragment;
            this.n = ra1Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c invoke() {
            yb3 c;
            f0.c i;
            c = uu0.c(this.n);
            androidx.lifecycle.g gVar = c instanceof androidx.lifecycle.g ? (androidx.lifecycle.g) c : null;
            if (gVar != null && (i = gVar.i()) != null) {
                return i;
            }
            f0.c i2 = this.m.i();
            k61.d(i2, "defaultViewModelProviderFactory");
            return i2;
        }
    }

    public ContactDevFragment() {
        ra1 b2 = va1.b(ab1.o, new i(new h(this)));
        this.L0 = uu0.b(this, kd2.b(net.metaquotes.metatrader4.ui.about.a.class), new j(b2), new k(null, b2), new l(this, b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b70 U2(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 3 ? b70.OTHER : b70.TRADING_ACCOUNT : b70.BUG : b70.SELECT_CATEGORY;
    }

    private final void X2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        String p = r0.p();
        ServerRecord serversGet = r0.serversGet(p);
        if (serversGet != null) {
            NavHostFragment.t0.a(this).K(R.id.nav_broker_info, new gh(serversGet.n).b());
            return;
        }
        ExceptionHandler.d(new IllegalArgumentException("Can't show broker info. Server not found. Name: [" + p + "]."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y2(a.InterfaceC0138a interfaceC0138a) {
        if (interfaceC0138a instanceof a.InterfaceC0138a.b) {
            k3();
        } else {
            if (!(interfaceC0138a instanceof a.InterfaceC0138a.C0139a)) {
                throw new yv1();
            }
            g3(((a.InterfaceC0138a.C0139a) interfaceC0138a).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(ContactDevFragment contactDevFragment, CheckBox checkBox, View view) {
        contactDevFragment.V2().n(checkBox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(ContactDevFragment contactDevFragment, View view) {
        contactDevFragment.V2().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(ContactDevFragment contactDevFragment, View view) {
        contactDevFragment.W2().a(contactDevFragment.R1(), "https://www.metaquotes.net/en/legal/policies");
    }

    private final void c3() {
        zh1 zh1Var = new zh1(Q1());
        zh1Var.F(R.string.contact_dev_err_broker_not_support);
        zh1Var.M(R.string.contact_dev_dialog_broker_contact, new DialogInterface.OnClickListener() { // from class: g70
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.d3(ContactDevFragment.this, dialogInterface, i2);
            }
        });
        zh1Var.I(R.string.contact_dev_dialog_continue, new DialogInterface.OnClickListener() { // from class: h70
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.e3(dialogInterface, i2);
            }
        });
        zh1Var.B(false);
        zh1Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(ContactDevFragment contactDevFragment, DialogInterface dialogInterface, int i2) {
        contactDevFragment.X2();
    }

    private final void f3(String str) {
        zh1 zh1Var = new zh1(Q1());
        zh1Var.R(R.string.send_error);
        zh1Var.G(str);
        zh1Var.M(R.string.ok, new DialogInterface.OnClickListener() { // from class: i70
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.h3(dialogInterface, i2);
            }
        });
        zh1Var.w();
    }

    private final void g3(Throwable th) {
        if (th instanceof ff1) {
            i3();
            return;
        }
        if (th instanceof oh) {
            c3();
        } else if (th instanceof c70) {
            f3(((c70) th).getMessage());
        } else {
            f3(o0(R.string.chat_login_unknmown_error));
        }
    }

    private final void i3() {
        zh1 zh1Var = new zh1(Q1());
        zh1Var.F(R.string.contact_dev_err_mq_not_support);
        zh1Var.M(R.string.contact_dev_dialog_continue, new DialogInterface.OnClickListener() { // from class: j70
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.j3(ContactDevFragment.this, dialogInterface, i2);
            }
        });
        zh1Var.B(false);
        zh1Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j3(ContactDevFragment contactDevFragment, DialogInterface dialogInterface, int i2) {
        Spinner spinner = contactDevFragment.M0;
        k61.b(spinner);
        spinner.setSelection(0);
    }

    private final void k3() {
        NavHostFragment.t0.a(this).P();
        zh1 zh1Var = new zh1(Q1());
        zh1Var.G(o0(R.string.contact_dev_submitted));
        zh1Var.M(R.string.ok, new DialogInterface.OnClickListener() { // from class: k70
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.l3(dialogInterface, i2);
            }
        });
        zh1Var.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m3(EditText editText, String str) {
        if (k61.a(editText.getText().toString(), str)) {
            return;
        }
        editText.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n3(TextInput textInput, String str) {
        if (k61.a(textInput.getText(), str)) {
            return;
        }
        textInput.setText(str);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_contact_dev, viewGroup, false);
    }

    public final net.metaquotes.metatrader4.ui.about.a V2() {
        return (net.metaquotes.metatrader4.ui.about.a) this.L0.getValue();
    }

    public final ag1 W2() {
        ag1 ag1Var = this.N0;
        if (ag1Var != null) {
            return ag1Var;
        }
        k61.r("webBrowser");
        return null;
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(R.string.contact_developer);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        this.J0 = (TextView) view.findViewById(R.id.privacy_policy_link);
        this.K0 = view.findViewById(R.id.company_info);
        TextInput textInput = (TextInput) view.findViewById(R.id.name);
        textInput.d(new b());
        TextInput textInput2 = (TextInput) view.findViewById(R.id.email);
        textInput2.d(new c());
        TextInput textInput3 = (TextInput) view.findViewById(R.id.title);
        textInput3.d(new d());
        EditText editText = (EditText) view.findViewById(R.id.description);
        editText.addTextChangedListener(new e());
        final CheckBox checkBox = (CheckBox) view.findViewById(R.id.checkbox);
        checkBox.setOnClickListener(new View.OnClickListener() { // from class: d70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactDevFragment.Z2(ContactDevFragment.this, checkBox, view2);
            }
        });
        RobotoButton robotoButton = (RobotoButton) view.findViewById(R.id.btn_contact_send);
        robotoButton.setOnClickListener(new View.OnClickListener() { // from class: e70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactDevFragment.a3(ContactDevFragment.this, view2);
            }
        });
        int c2 = i80.c(R1(), R.color.eula_link_color);
        a aVar = O0;
        TextView textView = this.J0;
        String o0 = o0(R.string.contact_privacy_policy);
        k61.d(o0, "getString(...)");
        aVar.b(textView, c2, o0, new View.OnClickListener() { // from class: f70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactDevFragment.b3(ContactDevFragment.this, view2);
            }
        });
        MetaTraderSpinner.a aVar2 = new MetaTraderSpinner.a(view.getContext(), R.layout.record_register_spinner, R.id.param_title);
        aVar2.setDropDownViewResource(R.layout.record_dropdown_contact_dev);
        aVar2.c(o0(R.string.contact_dev_select_category) + ":");
        aVar2.add(o0(R.string.contact_dev_select_category));
        aVar2.add(o0(R.string.contact_dev_category_bug));
        aVar2.add(o0(R.string.contact_dev_category_trading_account));
        aVar2.add(o0(R.string.category_other));
        Spinner spinner = (Spinner) view.findViewById(R.id.category_select);
        spinner.setAdapter((SpinnerAdapter) aVar2);
        spinner.setOnItemSelectedListener(new f());
        this.M0 = spinner;
        ob1 t0 = t0();
        k61.d(t0, "getViewLifecycleOwner(...)");
        ci.b(pb1.a(t0), null, null, new g(textInput, textInput2, textInput3, editText, checkBox, robotoButton, null), 3, null);
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f implements AdapterView.OnItemSelectedListener {
        f() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            ContactDevFragment.this.V2().o(ContactDevFragment.this.U2(i));
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(DialogInterface dialogInterface, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(DialogInterface dialogInterface, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l3(DialogInterface dialogInterface, int i2) {
    }
}
