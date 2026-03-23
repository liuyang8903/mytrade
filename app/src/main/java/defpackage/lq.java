package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.q;
import defpackage.pq;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lq extends tx2 implements cb0 {
    private static final Pattern u = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    private d2 n;
    private kt2 o;
    private ChatDialog p;
    private a r;
    private gi1 q = new gi1();
    private final ty1 s = new ty1() { // from class: jq
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            lq.this.r(i, i2, obj);
        }
    };
    private final ty1 t = new ty1() { // from class: kq
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            lq.this.s(i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private final long a;
        private final String b;
        private final String c;
        private final String d;
        private final String e;
        private final boolean f;
        private final boolean g;
        private int h;
        private Bitmap i;

        public a(long j, String str, String str2, String str3, String str4, boolean z, boolean z2, int i, Bitmap bitmap) {
            this.a = j;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = z;
            this.g = z2;
            this.h = i;
            this.i = bitmap;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f == aVar.f && this.g == aVar.g && Long.valueOf(this.a).equals(Long.valueOf(aVar.a)) && Objects.equals(this.b, aVar.b) && (((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(aVar.c)) || Objects.equals(this.c, aVar.c)) && (((TextUtils.isEmpty(this.d) && TextUtils.isEmpty(aVar.d)) || Objects.equals(this.d, aVar.d)) && (((TextUtils.isEmpty(this.e) && TextUtils.isEmpty(aVar.e)) || Objects.equals(this.e, aVar.e)) && Integer.valueOf(this.h).equals(Integer.valueOf(aVar.h)) && Objects.equals(this.i, aVar.i))))) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), this.b, this.c, this.d, this.e, Boolean.valueOf(this.f), Boolean.valueOf(this.g), Integer.valueOf(this.h), this.i);
        }
    }

    public lq(d2 d2Var, kt2 kt2Var) {
        this.n = d2Var;
        this.o = kt2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(int i, int i2, Object obj) {
        if (i == 1 && i2 == 30) {
            this.q.q(pq.a(pq.a.UPDATES_SUCCESS));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(int i, int i2, Object obj) {
        if (i == -13) {
            this.q.q(pq.a(pq.a.ERROR_INVITE_LINK_DUPLICATE));
        } else {
            this.q.q(pq.a(pq.a.ERROR_UNKNOWN));
        }
    }

    @Override // defpackage.cb0
    public void c(p61 p61Var) {
        bb0.f(this, p61Var);
        Publisher.unsubscribe(1020, this.s);
        Publisher.unsubscribe(1041, this.t);
    }

    @Override // defpackage.cb0
    public void d(p61 p61Var) {
        bb0.e(this, p61Var);
        Publisher.subscribe(1020, this.s);
        Publisher.subscribe(1041, this.t);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void e(p61 p61Var) {
        bb0.c(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void g(p61 p61Var) {
        bb0.b(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void j(p61 p61Var) {
        bb0.d(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void n(p61 p61Var) {
        bb0.a(this, p61Var);
    }

    public Locale p(int i) {
        return wt.c(i);
    }

    public q q() {
        return this.q;
    }

    public void t(a aVar) {
        this.q.q(pq.b(pq.a.SHOW_SAVE_BUTTON, Boolean.valueOf(!this.r.equals(aVar))));
    }

    public void u(a aVar) {
        if (y(aVar.b) && x(aVar.e)) {
            this.n.c1(aVar.a, aVar.i);
            this.n.y(aVar.a, aVar.b, aVar.g, aVar.f, false, aVar.c, aVar.d, aVar.e, aVar.h);
        }
    }

    public void v(a aVar) {
        this.r = aVar;
    }

    public lq w(ChatDialog chatDialog) {
        this.p = chatDialog;
        return this;
    }

    public boolean x(CharSequence charSequence) {
        boolean z = true;
        if (this.p.isChannel() && !TextUtils.isEmpty(charSequence) && !u.matcher(charSequence).matches()) {
            z = false;
        }
        if (!z) {
            this.q.q(pq.a(pq.a.ERROR_WRONG_INVITE_LINK));
        }
        return z;
    }

    public boolean y(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z = !isEmpty;
        if (isEmpty) {
            this.q.q(pq.a(pq.a.ERROR_TITLE_EMPTY));
        }
        return z;
    }
}
