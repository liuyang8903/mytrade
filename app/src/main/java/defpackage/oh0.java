package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class oh0 implements TextWatcher {
    private final EditText m;
    private final boolean n;
    private e.f o;
    private int p = Integer.MAX_VALUE;
    private int q = 0;
    private boolean r = true;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a extends e.f {
        private final Reference a;

        a(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            super.b();
            oh0.b((EditText) this.a.get(), 1);
        }
    }

    oh0(EditText editText, boolean z) {
        this.m = editText;
        this.n = z;
    }

    private e.f a() {
        if (this.o == null) {
            this.o = new a(this.m);
        }
        return this.o;
    }

    static void b(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            e.c().p(editableText);
            kh0.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.r) {
            return (this.n || e.i()) ? false : true;
        }
        return true;
    }

    public void c(boolean z) {
        if (this.r != z) {
            if (this.o != null) {
                e.c().u(this.o);
            }
            this.r = z;
            if (z) {
                b(this.m, e.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.m.isInEditMode() || d() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int e = e.c().e();
        if (e != 0) {
            if (e == 1) {
                e.c().s((Spannable) charSequence, i, i + i3, this.p, this.q);
                return;
            } else if (e != 3) {
                return;
            }
        }
        e.c().t(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
