package net.metaquotes.metatrader4.ui.about;

import android.app.AlertDialog;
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
import defpackage.b61;
import defpackage.bo1;
import defpackage.c70;
import defpackage.da1;
import defpackage.eh;
import defpackage.fy2;
import defpackage.g52;
import defpackage.gy2;
import defpackage.jr0;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.oh2;
import defpackage.p61;
import defpackage.q61;
import defpackage.qb0;
import defpackage.qu2;
import defpackage.re2;
import defpackage.s32;
import defpackage.sa0;
import defpackage.t51;
import defpackage.u41;
import defpackage.u50;
import defpackage.v11;
import defpackage.v50;
import defpackage.w11;
import defpackage.w51;
import defpackage.wn0;
import defpackage.wq0;
import defpackage.ya1;
import defpackage.yg;
import defpackage.yi2;
import defpackage.z41;
import defpackage.z80;
import defpackage.zr0;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.common.ui.RobotoButton;
import net.metaquotes.common.ui.TextInput;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.about.ContactDevFragment;
import net.metaquotes.metatrader4.ui.about.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ContactDevFragment extends net.metaquotes.metatrader4.ui.about.b {
    public static final a O0 = new a(null);
    private TextView J0;
    private View K0;
    private final t51 L0;
    private Spinner M0;
    public ya1 N0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private final SpannableString a(int i, String str) {
            int M = yi2.M(str, "{", 0, false, 6, null);
            int M2 = yi2.M(str, "}", 0, false, 6, null) - 1;
            try {
                SpannableString spannableString = new SpannableString(yi2.x(yi2.x(str, "{", "", false, 4, null), "}", "", false, 4, null));
                spannableString.setSpan(new ForegroundColorSpan(i), M, M2, 33);
                return spannableString;
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }

        public final void b(TextView textView, int i, String str, View.OnClickListener onClickListener) {
            v11.e(str, "rawString");
            v11.b(textView);
            textView.setText(a(i, str));
            textView.setOnClickListener(onClickListener);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends qb0 {
        b() {
        }

        @Override // defpackage.qb0
        public void a(String str) {
            v11.e(str, "value");
            ContactDevFragment.this.U2().y(str);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends qb0 {
        c() {
        }

        @Override // defpackage.qb0
        public void a(String str) {
            v11.e(str, "value");
            ContactDevFragment.this.U2().x(str);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d extends qb0 {
        d() {
        }

        @Override // defpackage.qb0
        public void a(String str) {
            v11.e(str, "value");
            ContactDevFragment.this.U2().z(str);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class e extends qb0 {
        e() {
        }

        @Override // defpackage.qb0
        public void a(String str) {
            v11.e(str, "value");
            ContactDevFragment.this.U2().w(str);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class g extends mk2 implements zr0 {
        int q;
        final /* synthetic */ TextInput s;
        final /* synthetic */ TextInput t;
        final /* synthetic */ TextInput u;
        final /* synthetic */ EditText v;
        final /* synthetic */ CheckBox w;
        final /* synthetic */ RobotoButton x;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends mk2 implements zr0 {
            int q;
            private /* synthetic */ Object r;
            final /* synthetic */ ContactDevFragment s;
            final /* synthetic */ TextInput t;
            final /* synthetic */ TextInput u;
            final /* synthetic */ TextInput v;
            final /* synthetic */ EditText w;
            final /* synthetic */ CheckBox x;
            final /* synthetic */ RobotoButton y;

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: net.metaquotes.metatrader4.ui.about.ContactDevFragment$g$a$a, reason: collision with other inner class name */
            static final class C0146a extends mk2 implements zr0 {
                int q;
                final /* synthetic */ ContactDevFragment r;
                final /* synthetic */ TextInput s;
                final /* synthetic */ TextInput t;
                final /* synthetic */ TextInput u;
                final /* synthetic */ EditText v;
                final /* synthetic */ CheckBox w;
                final /* synthetic */ RobotoButton x;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: net.metaquotes.metatrader4.ui.about.ContactDevFragment$g$a$a$a, reason: collision with other inner class name */
                static final class C0147a implements wn0 {
                    final /* synthetic */ ContactDevFragment m;
                    final /* synthetic */ TextInput n;
                    final /* synthetic */ TextInput o;
                    final /* synthetic */ TextInput p;
                    final /* synthetic */ EditText q;
                    final /* synthetic */ CheckBox r;
                    final /* synthetic */ RobotoButton s;

                    C0147a(ContactDevFragment contactDevFragment, TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton) {
                        this.m = contactDevFragment;
                        this.n = textInput;
                        this.o = textInput2;
                        this.p = textInput3;
                        this.q = editText;
                        this.r = checkBox;
                        this.s = robotoButton;
                    }

                    @Override // defpackage.wn0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(a.b bVar, n70 n70Var) {
                        ContactDevFragment contactDevFragment = this.m;
                        TextInput textInput = this.n;
                        v11.b(textInput);
                        contactDevFragment.m3(textInput, bVar.h());
                        ContactDevFragment contactDevFragment2 = this.m;
                        TextInput textInput2 = this.o;
                        v11.b(textInput2);
                        contactDevFragment2.m3(textInput2, bVar.g());
                        ContactDevFragment contactDevFragment3 = this.m;
                        TextInput textInput3 = this.p;
                        v11.b(textInput3);
                        contactDevFragment3.m3(textInput3, bVar.i());
                        ContactDevFragment contactDevFragment4 = this.m;
                        EditText editText = this.q;
                        v11.b(editText);
                        contactDevFragment4.l3(editText, bVar.f());
                        this.r.setChecked(bVar.c());
                        this.s.setEnabled(bVar.d());
                        return qu2.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0146a(ContactDevFragment contactDevFragment, TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton, n70 n70Var) {
                    super(2, n70Var);
                    this.r = contactDevFragment;
                    this.s = textInput;
                    this.t = textInput2;
                    this.u = textInput3;
                    this.v = editText;
                    this.w = checkBox;
                    this.x = robotoButton;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((C0146a) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new C0146a(this.r, this.s, this.t, this.u, this.v, this.w, this.x, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        oh2 r = this.r.U2().r();
                        C0147a c0147a = new C0147a(this.r, this.s, this.t, this.u, this.v, this.w, this.x);
                        this.q = 1;
                        if (r.b(c0147a, this) == c) {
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
            static final class b extends mk2 implements zr0 {
                int q;
                final /* synthetic */ ContactDevFragment r;

                /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
                /* renamed from: net.metaquotes.metatrader4.ui.about.ContactDevFragment$g$a$b$a, reason: collision with other inner class name */
                static final class C0148a implements wn0 {
                    final /* synthetic */ ContactDevFragment m;

                    C0148a(ContactDevFragment contactDevFragment) {
                        this.m = contactDevFragment;
                    }

                    @Override // defpackage.wn0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(a.InterfaceC0149a interfaceC0149a, n70 n70Var) {
                        this.m.X2(interfaceC0149a);
                        return qu2.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(ContactDevFragment contactDevFragment, n70 n70Var) {
                    super(2, n70Var);
                    this.r = contactDevFragment;
                }

                @Override // defpackage.zr0
                /* renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object r(l80 l80Var, n70 n70Var) {
                    return ((b) s(l80Var, n70Var)).x(qu2.a);
                }

                @Override // defpackage.cc
                public final n70 s(Object obj, n70 n70Var) {
                    return new b(this.r, n70Var);
                }

                @Override // defpackage.cc
                public final Object x(Object obj) {
                    Object c = w11.c();
                    int i = this.q;
                    if (i == 0) {
                        g52.b(obj);
                        re2 q = this.r.U2().q();
                        C0148a c0148a = new C0148a(this.r);
                        this.q = 1;
                        if (q.b(c0148a, this) == c) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ContactDevFragment contactDevFragment, TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton, n70 n70Var) {
                super(2, n70Var);
                this.s = contactDevFragment;
                this.t = textInput;
                this.u = textInput2;
                this.v = textInput3;
                this.w = editText;
                this.x = checkBox;
                this.y = robotoButton;
            }

            @Override // defpackage.zr0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object r(l80 l80Var, n70 n70Var) {
                return ((a) s(l80Var, n70Var)).x(qu2.a);
            }

            @Override // defpackage.cc
            public final n70 s(Object obj, n70 n70Var) {
                a aVar = new a(this.s, this.t, this.u, this.v, this.w, this.x, this.y, n70Var);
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
                oh.b(l80Var, null, null, new C0146a(this.s, this.t, this.u, this.v, this.w, this.x, this.y, null), 3, null);
                oh.b(l80Var, null, null, new b(this.s, null), 3, null);
                return qu2.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(TextInput textInput, TextInput textInput2, TextInput textInput3, EditText editText, CheckBox checkBox, RobotoButton robotoButton, n70 n70Var) {
            super(2, n70Var);
            this.s = textInput;
            this.t = textInput2;
            this.u = textInput3;
            this.v = editText;
            this.w = checkBox;
            this.x = robotoButton;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((g) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return ContactDevFragment.this.new g(this.s, this.t, this.u, this.v, this.w, this.x, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                p61 t0 = ContactDevFragment.this.t0();
                v11.d(t0, "getViewLifecycleOwner(...)");
                i.b bVar = i.b.p;
                a aVar = new a(ContactDevFragment.this, this.s, this.t, this.u, this.v, this.w, this.x, null);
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
    public static final class h extends z41 implements jr0 {
        final /* synthetic */ Fragment n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Fragment fragment) {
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
    public static final class i extends z41 implements jr0 {
        final /* synthetic */ jr0 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(jr0 jr0Var) {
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
    public static final class j extends z41 implements jr0 {
        final /* synthetic */ t51 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(t51 t51Var) {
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
    public static final class k extends z41 implements jr0 {
        final /* synthetic */ jr0 n;
        final /* synthetic */ t51 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(jr0 jr0Var, t51 t51Var) {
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
    public static final class l extends z41 implements jr0 {
        final /* synthetic */ Fragment n;
        final /* synthetic */ t51 o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Fragment fragment, t51 t51Var) {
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

    public ContactDevFragment() {
        t51 b2 = w51.b(b61.o, new i(new h(this)));
        this.L0 = wq0.b(this, s32.b(net.metaquotes.metatrader4.ui.about.a.class), new j(b2), new k(null, b2), new l(this, b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u50 T2(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 3 ? u50.OTHER : u50.TRADING_ACCOUNT : u50.BUG : u50.SELECT_CATEGORY;
    }

    private final void W2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        String p = r0.p();
        ServerRecord serversGet = r0.serversGet(p);
        if (serversGet != null) {
            NavHostFragment.t0.a(this).K(R.id.nav_broker_info, new yg(serversGet.n).b());
            return;
        }
        ExceptionHandler.d(new IllegalArgumentException("Can't show broker info. Server not found. Name: [" + p + "]."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X2(a.InterfaceC0149a interfaceC0149a) {
        if (interfaceC0149a instanceof a.InterfaceC0149a.b) {
            j3();
        } else {
            if (!(interfaceC0149a instanceof a.InterfaceC0149a.C0150a)) {
                throw new bo1();
            }
            f3(((a.InterfaceC0149a.C0150a) interfaceC0149a).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y2(ContactDevFragment contactDevFragment, CheckBox checkBox, View view) {
        contactDevFragment.U2().u(checkBox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z2(ContactDevFragment contactDevFragment, View view) {
        contactDevFragment.U2().t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(ContactDevFragment contactDevFragment, View view) {
        contactDevFragment.V2().a(contactDevFragment.R1(), "https://www.metaquotes.net/en/legal/policies");
    }

    private final void b3() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Q1());
        builder.setMessage(R.string.contact_dev_err_broker_not_support);
        builder.setPositiveButton(R.string.contact_dev_dialog_broker_contact, new DialogInterface.OnClickListener() { // from class: z50
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.c3(ContactDevFragment.this, dialogInterface, i2);
            }
        });
        builder.setNegativeButton(R.string.contact_dev_dialog_continue, new DialogInterface.OnClickListener() { // from class: a60
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.d3(dialogInterface, i2);
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c3(ContactDevFragment contactDevFragment, DialogInterface dialogInterface, int i2) {
        contactDevFragment.W2();
    }

    private final void e3(String str) {
        AlertDialog.Builder builder = new AlertDialog.Builder(Q1());
        builder.setTitle(R.string.send_error);
        builder.setMessage(str);
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: b60
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.g3(dialogInterface, i2);
            }
        });
        builder.show();
    }

    private final void f3(Throwable th) {
        if (th instanceof da1) {
            h3();
            return;
        }
        if (th instanceof eh) {
            b3();
        } else if (th instanceof v50) {
            e3(((v50) th).getMessage());
        } else {
            e3(o0(R.string.chat_login_unknmown_error));
        }
    }

    private final void h3() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Q1());
        builder.setMessage(R.string.contact_dev_err_mq_not_support);
        builder.setPositiveButton(R.string.contact_dev_dialog_continue, new DialogInterface.OnClickListener() { // from class: c60
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.i3(ContactDevFragment.this, dialogInterface, i2);
            }
        });
        builder.setCancelable(false);
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i3(ContactDevFragment contactDevFragment, DialogInterface dialogInterface, int i2) {
        Spinner spinner = contactDevFragment.M0;
        v11.b(spinner);
        spinner.setSelection(0);
    }

    private final void j3() {
        NavHostFragment.t0.a(this).P();
        AlertDialog.Builder builder = new AlertDialog.Builder(Q1());
        builder.setMessage(o0(R.string.contact_dev_submitted));
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: d60
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ContactDevFragment.k3(dialogInterface, i2);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l3(EditText editText, String str) {
        if (v11.a(editText.getText().toString(), str)) {
            return;
        }
        editText.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m3(TextInput textInput, String str) {
        if (v11.a(textInput.getText(), str)) {
            return;
        }
        textInput.setText(str);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v11.e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_contact_dev, viewGroup, false);
    }

    public final net.metaquotes.metatrader4.ui.about.a U2() {
        return (net.metaquotes.metatrader4.ui.about.a) this.L0.getValue();
    }

    public final ya1 V2() {
        ya1 ya1Var = this.N0;
        if (ya1Var != null) {
            return ya1Var;
        }
        v11.r("webBrowser");
        return null;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.contact_developer);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        v11.e(view, "view");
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
        checkBox.setOnClickListener(new View.OnClickListener() { // from class: w50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactDevFragment.Y2(ContactDevFragment.this, checkBox, view2);
            }
        });
        RobotoButton robotoButton = (RobotoButton) view.findViewById(R.id.btn_contact_send);
        robotoButton.setOnClickListener(new View.OnClickListener() { // from class: x50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactDevFragment.Z2(ContactDevFragment.this, view2);
            }
        });
        int c2 = c70.c(R1(), R.color.eula_link_color);
        a aVar = O0;
        TextView textView = this.J0;
        String o0 = o0(R.string.contact_privacy_policy);
        v11.d(o0, "getString(...)");
        aVar.b(textView, c2, o0, new View.OnClickListener() { // from class: y50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ContactDevFragment.a3(ContactDevFragment.this, view2);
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
        p61 t0 = t0();
        v11.d(t0, "getViewLifecycleOwner(...)");
        oh.b(q61.a(t0), null, null, new g(textInput, textInput2, textInput3, editText, checkBox, robotoButton, null), 3, null);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f implements AdapterView.OnItemSelectedListener {
        f() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            ContactDevFragment.this.U2().v(ContactDevFragment.this.T2(i));
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(DialogInterface dialogInterface, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(DialogInterface dialogInterface, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k3(DialogInterface dialogInterface, int i2) {
    }
}
