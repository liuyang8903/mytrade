package net.metaquotes.channels;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.an;
import defpackage.ax0;
import defpackage.c12;
import defpackage.c22;
import defpackage.dx0;
import defpackage.ff;
import defpackage.gm1;
import defpackage.m21;
import defpackage.nm;
import defpackage.o5;
import defpackage.p12;
import defpackage.px0;
import defpackage.sc1;
import defpackage.sx0;
import defpackage.u02;
import defpackage.x12;
import defpackage.yp1;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatBannedUsersFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatBannedUsersFragment extends i1 {
    gm1 L0;
    ax0 M0;
    private an N0;
    private a O0;
    private View P0;
    private EditText Q0;
    private ImageView R0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class a extends m21 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.channels.ChatBannedUsersFragment$a$a, reason: collision with other inner class name */
        public class C0124a extends RecyclerView.d0 {
            private final AppCompatTextView u;
            private final AppCompatTextView v;
            private final ImageView w;

            public C0124a(View view) {
                super(view);
                this.u = (AppCompatTextView) view.findViewById(c12.F2);
                this.v = (AppCompatTextView) view.findViewById(c12.d2);
                this.w = (ImageView) view.findViewById(c12.D1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void Q(ChatUser chatUser, View view) {
                ChatBannedUsersFragment.this.g3(chatUser);
            }

            public void P(final ChatUser chatUser) {
                nm.c(chatUser).c(this.w).e();
                this.u.setText(chatUser.name);
                this.v.setText(chatUser.login);
                this.a.setOnClickListener(new View.OnClickListener() { // from class: wm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatBannedUsersFragment.a.C0124a.this.Q(chatUser, view);
                    }
                });
            }
        }

        @Override // defpackage.m21
        protected int O(int i) {
            return p12.E;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public boolean I(ChatUser chatUser, ChatUser chatUser2) {
            return Objects.equals(chatUser, chatUser2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public boolean J(ChatUser chatUser, ChatUser chatUser2) {
            return chatUser.id == chatUser2.id;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public void P(C0124a c0124a, ChatUser chatUser) {
            c0124a.P(chatUser);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.m21
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public C0124a R(View view, int i) {
            return new C0124a(view);
        }

        private a() {
        }
    }

    private void X2() {
        if (!this.M0.d() || this.y0.a()) {
            return;
        }
        new ff(H(), N(), s0()).X(x12.o).O(u02.j).Q(new dx0() { // from class: sm
            @Override // defpackage.dx0
            public final void a() {
                ChatBannedUsersFragment.this.a3();
            }
        });
    }

    private void Y2() {
        an anVar = (an) new androidx.lifecycle.f0(this).b(an.class);
        this.N0 = anVar;
        anVar.p().j(t0(), new yp1() { // from class: pm
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatBannedUsersFragment.this.b3((List) obj);
            }
        });
    }

    private void Z2() {
        this.P0 = s2(c12.e1);
        ImageView imageView = (ImageView) s2(c12.J1);
        this.R0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: qm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatBannedUsersFragment.this.c3(view);
            }
        });
        EditText editText = (EditText) s2(c12.V0);
        this.Q0 = editText;
        editText.addTextChangedListener(new px0() { // from class: rm
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                ChatBannedUsersFragment.this.d3(str);
            }
        });
        RecyclerView recyclerView = (RecyclerView) s2(c12.o3);
        recyclerView.setItemAnimator(null);
        a aVar = new a();
        this.O0 = aVar;
        recyclerView.setAdapter(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3() {
        this.L0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(List list) {
        N2(this.P0, list.isEmpty());
        this.O0.S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(View view) {
        this.Q0.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d3(String str) {
        o5.k(this.R0, 100);
        N2(this.R0, !TextUtils.isEmpty(str));
        this.N0.s(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e3(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        K2(x12.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(ChatUser chatUser, DialogInterface dialogInterface, int i) {
        this.N0.t(chatUser, new sx0() { // from class: vm
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatBannedUsersFragment.this.e3((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g3(final ChatUser chatUser) {
        new sc1(R1(), c22.b).p(p0(x12.u0, chatUser.name)).E(o0(x12.t0), new DialogInterface.OnClickListener() { // from class: tm
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ChatBannedUsersFragment.this.f3(chatUser, dialogInterface, i);
            }
        }).A(o0(x12.d), new DialogInterface.OnClickListener() { // from class: um
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).q();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.m, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.M0.d()) {
            return;
        }
        G2(x12.o);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        X2();
        Z2();
        Y2();
        this.N0.r();
    }
}
