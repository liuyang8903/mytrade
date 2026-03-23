package net.metaquotes.channels;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.aa2;
import defpackage.ax0;
import defpackage.c12;
import defpackage.en;
import defpackage.et0;
import defpackage.f52;
import defpackage.gm1;
import defpackage.jl1;
import defpackage.lt;
import defpackage.no;
import defpackage.p12;
import defpackage.px0;
import defpackage.rv0;
import defpackage.ty1;
import defpackage.ui1;
import defpackage.uy;
import defpackage.x12;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatGroupConstructor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatGroupConstructor extends q1 implements AdapterView.OnItemClickListener, View.OnClickListener {
    private final List L0;
    private ViewGroup M0;
    private ChatSearchView N0;
    private View O0;
    private View P0;
    private EditText Q0;
    private ImageView R0;
    d2 S0;
    gm1 T0;
    ax0 U0;
    private final View.OnClickListener V0;
    private final ty1 W0;
    private no X0;
    private final f52 Y0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (ChatGroupConstructor.this.H() == null) {
                return;
            }
            if (i != 18) {
                if (i == 16 && i2 == -9) {
                    ChatGroupConstructor.this.K2(x12.S);
                    return;
                }
                return;
            }
            if (obj instanceof ChatDialog) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ChatDialog) obj).id);
                jl1.a aVar = new jl1.a();
                if (ChatGroupConstructor.this.y0.a()) {
                    ChatGroupConstructor chatGroupConstructor = ChatGroupConstructor.this;
                    chatGroupConstructor.T0.c(chatGroupConstructor);
                } else {
                    aVar.g(ChatGroupConstructor.this.U0.b(), false);
                }
                ChatGroupConstructor.this.T0.b(ChatGroupConstructor.this.y0.a() ? c12.z0 : c12.v0, c12.M2, bundle, aVar.a());
            } else if (-13 == i2) {
                ChatGroupConstructor.this.K2(x12.J);
                ChatGroupConstructor chatGroupConstructor2 = ChatGroupConstructor.this;
                chatGroupConstructor2.T0.c(chatGroupConstructor2);
            } else {
                ChatGroupConstructor.this.K2(x12.u);
            }
            ChatGroupConstructor.this.O0.setEnabled(true);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements f52 {
        b() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            if (ChatGroupConstructor.this.N0 != null) {
                ChatGroupConstructor.this.N0.e(new ArrayList());
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (ChatGroupConstructor.this.N0 != null) {
                ChatGroupConstructor.this.N0.e(list);
            }
        }
    }

    public ChatGroupConstructor() {
        super(2);
        this.L0 = new ArrayList();
        this.V0 = new View.OnClickListener() { // from class: ot
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatGroupConstructor.this.Z2(view);
            }
        };
        this.W0 = new a();
        this.Y0 = new b();
    }

    private void U2(ChatUser chatUser) {
        FragmentActivity H = H();
        if (H == null || chatUser == null) {
            return;
        }
        for (int i = 0; i < this.L0.size(); i++) {
            if (((ChatUser) this.L0.get(i)).id == chatUser.id) {
                return;
            }
        }
        this.L0.add(chatUser);
        uy uyVar = new uy(H, this.S0);
        uyVar.setUser(chatUser);
        uyVar.setOnClickListener(this.V0);
        this.M0.addView(uyVar);
        this.N0.c(this.L0);
    }

    private void V2() {
        if (s0() == null) {
            return;
        }
        Bundle L = L();
        if (L == null) {
            this.T0.c(this);
            return;
        }
        lt ltVar = (lt) L.getSerializable("group");
        en enVar = (en) L.getSerializable("channel");
        Bitmap bitmap = (Bitmap) this.X0.m().f();
        if (enVar != null) {
            this.S0.A(enVar, bitmap, Y2(), null);
        } else if (ltVar != null) {
            this.S0.B(ltVar, bitmap, Y2(), null);
        }
        this.O0.setEnabled(false);
    }

    private void W2(ChatUser chatUser) {
        if (chatUser == null) {
            return;
        }
        for (int i = 0; i < this.L0.size(); i++) {
            if (((ChatUser) this.L0.get(i)).id == chatUser.id) {
                this.L0.remove(i);
                this.M0.removeViewAt(i);
                this.N0.c(this.L0);
                return;
            }
        }
    }

    private String X2(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        Serializable serializable = bundle.getSerializable("group");
        if (serializable instanceof lt) {
            return ((lt) serializable).d();
        }
        Serializable serializable2 = bundle.getSerializable("channel");
        if (serializable2 instanceof en) {
            return ((en) serializable2).e();
        }
        return null;
    }

    private List Y2() {
        ArrayList arrayList = new ArrayList(this.L0.size());
        for (int i = 0; i < this.L0.size(); i++) {
            arrayList.add(Long.valueOf(((ChatUser) this.L0.get(i)).id));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        Object tag = view == null ? null : view.getTag();
        if (tag instanceof ChatUser) {
            W2((ChatUser) tag);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3(String str) {
        c3(str, c12.y0);
        v2(this.R0, TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        this.Q0.setText("");
    }

    private void c3(String str, int i) {
        boolean z = TextUtils.isEmpty(str) || str.trim().length() < 3;
        this.P0.setVisibility(z ? 0 : 8);
        this.N0.setVisibility(z ? 8 : 0);
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str.length() >= 3) {
            this.S0.r(new aa2(str, this.Y0));
        } else if (TextUtils.isEmpty(str)) {
            this.S0.r(new et0(4, i));
        }
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        ui1 s = NavHostFragment.o2(this).s(c12.W);
        this.X0 = (no) new androidx.lifecycle.f0(s, rv0.a(R1(), s)).b(no.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.n, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        String X2 = X2(L());
        if (TextUtils.isEmpty(X2)) {
            G2(x12.e);
        } else {
            H2(X2);
        }
        H();
        Publisher.subscribe(1020, this.W0);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(1020, this.W0);
        this.S0.a1();
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.M0 = (ViewGroup) view.findViewById(c12.a2);
        this.P0 = view.findViewById(c12.e1);
        int i = c12.y0;
        ChatSearchView chatSearchView = (ChatSearchView) view.findViewById(i);
        this.N0 = chatSearchView;
        if (chatSearchView != null) {
            chatSearchView.setMql5Chat(this.S0);
            this.N0.setOnItemClickListener(this);
        }
        this.Q0 = (EditText) view.findViewById(c12.V0);
        this.R0 = (ImageView) view.findViewById(c12.F3);
        this.Q0.addTextChangedListener(new px0() { // from class: mt
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                ox0.b(this, charSequence, i2, i3, i4);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                ox0.c(this, charSequence, i2, i3, i4);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                ChatGroupConstructor.this.a3(str);
            }
        });
        this.R0.setOnClickListener(new View.OnClickListener() { // from class: nt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatGroupConstructor.this.b3(view2);
            }
        });
        c3(null, i);
        View findViewById = view.findViewById(c12.C0);
        this.O0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        V2();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ChatUser d = this.N0.d(i);
        if (d == null || d.login == null) {
            return;
        }
        for (int i2 = 0; i2 < this.L0.size(); i2++) {
            if (((ChatUser) this.L0.get(i2)).id == d.id) {
                W2(d);
                return;
            }
        }
        U2(d);
        this.Q0.setText("");
    }
}
