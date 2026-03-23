package net.metaquotes.channels;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import defpackage.aa2;
import defpackage.c12;
import defpackage.c22;
import defpackage.et0;
import defpackage.f52;
import defpackage.p12;
import defpackage.pf1;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ChatSearchView;
import net.metaquotes.channels.SearchView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class b extends PopupWindow implements SearchView.b, AdapterView.OnItemClickListener, ChatSearchView.b {
    private ChatSearchView m;
    private View n;
    private List o;
    private final d2 p;
    private final long q;
    private final f52 r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f52 {
        a() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            if (b.this.m != null) {
                b.this.m.e(new ArrayList());
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            if (b.this.m != null) {
                b.this.m.e(list);
            }
        }
    }

    b(Context context, d2 d2Var, long j) {
        super(context);
        this.r = new a();
        this.p = d2Var;
        this.q = j;
        View inflate = View.inflate(context, p12.J, null);
        setContentView(inflate);
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(c22.a);
        setHeight(-2);
        setWidth(300);
        Resources resources = context.getResources();
        if (resources != null) {
            setBackgroundDrawable(new j2(resources, 0, pf1.b(2.0f), pf1.b(5.0f), pf1.b(5.0f)));
            setWidth((int) pf1.b(300.0f));
        }
        c(inflate, null);
    }

    public void b(List list) {
        this.o = list;
        this.m.c(list);
    }

    public void c(View view, Bundle bundle) {
        SearchView searchView = (SearchView) view.findViewById(c12.q1);
        if (searchView != null) {
            searchView.b("", true);
            searchView.setOnQueryTextListener(this);
        }
        this.m = (ChatSearchView) view.findViewById(c12.x0);
        this.n = view.findViewById(c12.i2);
        ChatSearchView chatSearchView = this.m;
        if (chatSearchView != null) {
            chatSearchView.setMql5Chat(this.p);
            this.m.setOnItemClickListener(this);
            this.m.setOnDataListener(this);
        }
    }

    @Override // net.metaquotes.channels.ChatSearchView.b
    public void d(List list) {
        int size = list == null ? 0 : list.size();
        View view = this.n;
        if (view != null) {
            view.setVisibility(size == 0 ? 0 : 8);
        }
        ChatSearchView chatSearchView = this.m;
        if (chatSearchView != null) {
            chatSearchView.setVisibility(size == 0 ? 8 : 0);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ChatUser d = this.m.d(i);
        ChatDialog J = this.p.J(this.q);
        if (d == null || d.login == null || J == null) {
            return;
        }
        if (this.o != null) {
            for (int i2 = 0; i2 < this.o.size(); i2++) {
                if (((ChatUser) this.o.get(i2)).id == d.id) {
                    return;
                }
            }
        }
        if (this.p.q0(J.id, d)) {
            dismiss();
        }
    }

    @Override // net.metaquotes.channels.SearchView.b
    public boolean onQueryTextChange(String str) {
        if (str != null) {
            str = str.trim();
        }
        if (str != null && str.length() >= 3) {
            this.p.r(new aa2(str, this.r));
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            this.p.r(new et0(4, c12.x0));
            return true;
        }
        d(null);
        return true;
    }

    @Override // net.metaquotes.channels.SearchView.b
    public boolean onQueryTextSubmit(String str) {
        return false;
    }
}
