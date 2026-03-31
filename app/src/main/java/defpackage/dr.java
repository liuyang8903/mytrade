package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.q;
import defpackage.hr;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dr extends lb3 {
    private static final Pattern i = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]{4,63}$");
    private e2 b;
    private s63 c;
    private ChatDialog d;
    private a f;
    private ho1 e = new ho1();
    private final e82 g = new e82() { // from class: br
        @Override // defpackage.e82
        public final void a(int i2, int i3, Object obj) {
            dr.this.k(i2, i3, obj);
        }
    };
    private final e82 h = new e82() { // from class: cr
        @Override // defpackage.e82
        public final void a(int i2, int i3, Object obj) {
            dr.this.l(i2, i3, obj);
        }
    };

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    public dr(e2 e2Var, s63 s63Var) {
        this.b = e2Var;
        this.c = s63Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(int i2, int i3, Object obj) {
        if (i2 == 1 && i3 == 30) {
            this.e.q(hr.a(hr.a.UPDATES_SUCCESS));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(int i2, int i3, Object obj) {
        if (i2 == -13) {
            this.e.q(hr.a(hr.a.ERROR_INVITE_LINK_DUPLICATE));
        } else {
            this.e.q(hr.a(hr.a.ERROR_UNKNOWN));
        }
    }

    public Locale i(int i2) {
        return ou.c(i2);
    }

    public q j() {
        return this.e;
    }

    public void m(a aVar) {
        this.e.q(hr.b(hr.a.SHOW_SAVE_BUTTON, Boolean.valueOf(!this.f.equals(aVar))));
    }

    public void n(a aVar) {
        if (t(aVar.b) && s(aVar.e)) {
            this.b.c1(aVar.a, aVar.i);
            this.b.y(aVar.a, aVar.b, aVar.g, aVar.f, false, aVar.c, aVar.d, aVar.e, aVar.h);
        }
    }

    public void o(a aVar) {
        this.f = aVar;
    }

    public dr p(ChatDialog chatDialog) {
        this.d = chatDialog;
        return this;
    }

    public void q() {
        Publisher.subscribe(1020, this.g);
        Publisher.subscribe(1041, this.h);
    }

    public void r() {
        Publisher.unsubscribe(1020, this.g);
        Publisher.unsubscribe(1041, this.h);
    }

    public boolean s(CharSequence charSequence) {
        boolean z = true;
        if (this.d.isChannel() && !TextUtils.isEmpty(charSequence) && !i.matcher(charSequence).matches()) {
            z = false;
        }
        if (!z) {
            this.e.q(hr.a(hr.a.ERROR_WRONG_INVITE_LINK));
        }
        return z;
    }

    public boolean t(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z = !isEmpty;
        if (isEmpty) {
            this.e.q(hr.a(hr.a.ERROR_TITLE_EMPTY));
        }
        return z;
    }
}
