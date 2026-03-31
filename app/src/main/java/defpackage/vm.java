package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dl0;
import defpackage.vm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.a1;
import net.metaquotes.channels.e2;
import net.metaquotes.channels.v;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vm extends j01 {
    e2 M0;
    private a1 N0;
    private ChatDialog O0;
    private TextView P0;
    private TextView Q0;
    private EditText R0;
    private ImageView S0;
    private TextView T0;
    private RecyclerView U0;
    private b V0;
    private Button W0;
    private View X0;
    private View Y0;
    private long Z0;
    private e21 b1;
    private p11 c1;
    private List f1;
    private dl0.a a1 = dl0.a.ADMIN;
    private Runnable d1 = new Runnable() { // from class: nm
        @Override // java.lang.Runnable
        public final void run() {
            vm.this.A3();
        }
    };
    private Runnable e1 = new Runnable() { // from class: om
        @Override // java.lang.Runnable
        public final void run() {
            vm.this.p3();
        }
    };

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.a.values().length];
            a = iArr;
            try {
                iArr[v.a.USERS_LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v.a.USERS_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[v.a.USERS_TO_ADD_COUNT_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[v.a.SEARCH_USERS_LOADED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[v.a.INVITE_FAIL_BANNED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[v.a.INVITE_TO_GROUP_FAIL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[v.a.INVITE_TO_CHANNEL_FAIL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[v.a.CREATE_CHAT_BANNED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[v.a.LOADING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[v.a.ACCESS_SET_BANNED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends c71 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public class a extends RecyclerView.d0 {
            private TextView u;
            private ImageView v;
            private CheckBox w;

            public a(View view) {
                super(view);
                this.u = (TextView) view.findViewById(ma2.A2);
                this.v = (ImageView) view.findViewById(ma2.y1);
                this.w = (CheckBox) view.findViewById(ma2.j0);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void Q(dl0 dl0Var, View view) {
                if (this.w.isChecked()) {
                    vm.this.N0.j(dl0Var);
                } else {
                    vm.this.N0.A(dl0Var);
                }
                vm.this.B3();
            }

            public void P(final dl0 dl0Var) {
                this.u.setText(String.format(Locale.getDefault(), "%s (%s)", dl0Var.name, dl0Var.login));
                fn.c(dl0Var).c(this.v).e();
                this.w.setChecked(vm.this.N0.m(dl0Var));
                this.w.setOnClickListener(new View.OnClickListener() { // from class: wm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        vm.b.a.this.Q(dl0Var, view);
                    }
                });
            }
        }

        @Override // defpackage.c71
        protected int O(int i) {
            return za2.C;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public boolean I(dl0 dl0Var, dl0 dl0Var2) {
            return Objects.equals(dl0Var, dl0Var2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public boolean J(dl0 dl0Var, dl0 dl0Var2) {
            return dl0Var.id == dl0Var2.id;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public void P(a aVar, dl0 dl0Var) {
            aVar.P(dl0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.c71
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public a R(View view, int i) {
            return new a(view);
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A3() {
        String obj = this.R0.getText().toString();
        if (obj.length() >= 3) {
            this.N0.C(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B3() {
        this.T0.setText(String.format(Locale.getDefault(), o0(hb2.z0), String.valueOf(this.N0.q().size())));
    }

    public static /* synthetic */ void X2(DialogInterface dialogInterface) {
        if (dialogInterface instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) dialogInterface).r().O0(false);
        }
    }

    private boolean h3() {
        ChatDialog J = this.M0.J(this.Z0);
        this.O0 = J;
        if (J != null) {
            return true;
        }
        n2();
        return false;
    }

    private void i3() {
        a1 a1Var = (a1) new f0(this).b(a1.class);
        this.N0 = a1Var;
        a1Var.s().j(t0(), new zx1() { // from class: pm
            @Override // defpackage.zx1
            public final void d(Object obj) {
                vm.this.k3((v) obj);
            }
        });
        this.N0.D(this.Z0).E(this.a1);
        List list = this.f1;
        if (list != null) {
            this.N0.F(list);
        }
    }

    private void j3() {
        F2(ma2.A).setOnClickListener(new View.OnClickListener() { // from class: rm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vm.this.l3(view);
            }
        });
        TextView textView = (TextView) F2(ma2.e4);
        this.P0 = textView;
        textView.setText(lz.d(this.a1));
        this.Q0 = (TextView) F2(ma2.x4);
        EditText editText = (EditText) F2(ma2.Q0);
        this.R0 = editText;
        editText.addTextChangedListener(new b21() { // from class: sm
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                a21.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.b21
            public final void q(String str) {
                vm.this.m3(str);
            }
        });
        ImageView imageView = (ImageView) F2(ma2.E1);
        this.S0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vm.this.n3(view);
            }
        });
        this.Y0 = F2(ma2.X1);
        this.T0 = (TextView) F2(ma2.h4);
        RecyclerView recyclerView = (RecyclerView) F2(ma2.p3);
        this.U0 = recyclerView;
        recyclerView.setItemAnimator(null);
        b bVar = new b();
        this.V0 = bVar;
        this.U0.setAdapter(bVar);
        this.X0 = F2(ma2.W1);
        Button button = (Button) F2(ma2.x3);
        this.W0 = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: um
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vm.this.o3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k3(v vVar) {
        switch (a.a[vVar.a.ordinal()]) {
            case 1:
                t3((List) vVar.b, true);
                break;
            case 2:
                t3((List) vVar.b, false);
                break;
            case 3:
                r3(((Boolean) vVar.b).booleanValue());
                break;
            case 4:
                s3((List) vVar.b);
                break;
            case 5:
                O2(hb2.k);
                break;
            case 6:
                P2(hb2.A, (String) vVar.b);
                break;
            case 7:
                P2(hb2.p, (String) vVar.b);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m3(String str) {
        S2(this.Y0, str.length() >= 3);
        S2(this.S0, !TextUtils.isEmpty(str));
        R2(this.W0);
        this.R0.removeCallbacks(this.d1);
        this.R0.postDelayed(this.d1, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n3(View view) {
        this.R0.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o3(View view) {
        u3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p3() {
        p11 p11Var = this.c1;
        if (p11Var != null) {
            p11Var.a();
        }
        n2();
    }

    private void q3() {
        this.N0.w();
    }

    private void r3(boolean z) {
        this.W0.setEnabled(!z);
    }

    private void s3(List list) {
        if (this.f1 != null) {
            ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                dl0 dl0Var = (dl0) listIterator.next();
                for (dl0 dl0Var2 : this.f1) {
                    if (dl0Var.b() != dl0Var2.b() && dl0Var.id == dl0Var2.id) {
                        listIterator.remove();
                    }
                }
            }
        }
        J2(this.Y0);
        this.V0.S(list);
        this.U0.m1(0);
    }

    private void t3(List list, boolean z) {
        if (z) {
            this.N0.p(list, this.a1);
        }
        p5.m(this.Q0, 100);
        w03.c(this.Q0, this.N0.r(list));
        B3();
        J2(this.Y0);
    }

    private void u3() {
        if (this.Z0 != -1 || this.b1 == null) {
            R2(this.X0);
            J2(this.W0);
            this.N0.B();
            S1().postDelayed(this.e1, 2000L);
            return;
        }
        List x = this.N0.x();
        Iterator it = x.iterator();
        while (it.hasNext()) {
            ((dl0) it.next()).f(this.a1);
        }
        ArrayList arrayList = new ArrayList(this.f1);
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            dl0 dl0Var = (dl0) listIterator.next();
            if (dl0Var.d() == 2 && dl0Var.b() == this.a1) {
                listIterator.remove();
            }
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            dl0 dl0Var2 = (dl0) arrayList.get(i3);
            if (dl0Var2.d() == 1 && dl0Var2.b() == this.a1) {
                i2 = i3;
            }
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            dl0 dl0Var3 = (dl0) obj;
            if (dl0Var3.d() == 1) {
                if (dl0Var3.b() == dl0.a.ADMIN) {
                    dl0Var3.g(0);
                } else if (dl0Var3.b() == dl0.a.MODERATOR) {
                    dl0Var3.g(0);
                } else if (dl0Var3.b() == dl0.a.WRITER) {
                    dl0Var3.g(0);
                } else {
                    dl0Var3.g(0);
                }
            }
        }
        arrayList.addAll(i2 + 1, x);
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            dl0 dl0Var4 = (dl0) arrayList.get(i9);
            if (dl0Var4.d() == 2) {
                if (dl0Var4.b() == dl0.a.ADMIN) {
                    i5++;
                } else if (dl0Var4.b() == dl0.a.MODERATOR) {
                    i6++;
                } else if (dl0Var4.b() == dl0.a.WRITER) {
                    i8++;
                } else {
                    i7++;
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            dl0 dl0Var5 = (dl0) obj2;
            if (dl0Var5.d() == 1) {
                if (dl0Var5.b() == dl0.a.ADMIN) {
                    dl0Var5.g(i5);
                } else if (dl0Var5.b() == dl0.a.MODERATOR) {
                    dl0Var5.g(i6);
                } else if (dl0Var5.b() == dl0.a.WRITER) {
                    dl0Var5.g(i8);
                } else {
                    dl0Var5.g(i7);
                }
            }
        }
        e21 e21Var = this.b1;
        if (e21Var != null) {
            e21Var.a(arrayList);
        }
        n2();
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.a;
    }

    @Override // defpackage.kg
    public String I2() {
        return vm.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        j3();
        i3();
        if (this.Z0 != -1) {
            h3();
            q3();
        }
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        EditText editText = this.R0;
        if (editText != null) {
            editText.removeCallbacks(this.d1);
        }
    }

    @Override // defpackage.lg, androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        this.N0.G();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        this.N0.H();
    }

    @Override // defpackage.kg, com.google.android.material.bottomsheet.b, defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        s2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: qm
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                vm.X2(dialogInterface);
            }
        });
        return s2;
    }

    public vm v3(e21 e21Var) {
        this.b1 = e21Var;
        return this;
    }

    public vm w3(long j) {
        this.Z0 = j;
        return this;
    }

    public vm x3(p11 p11Var) {
        this.c1 = p11Var;
        return this;
    }

    public vm y3(List list) {
        this.f1 = list;
        return this;
    }

    public vm z3(dl0.a aVar) {
        this.a1 = aVar;
        return this;
    }
}
