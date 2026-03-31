package defpackage;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class xj0 implements InputFilter {
    private final TextView m;
    private e.f n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a extends e.f {
        private final Reference a;
        private final Reference b;

        a(TextView textView, xj0 xj0Var) {
            this.a = new WeakReference(textView);
            this.b = new WeakReference(xj0Var);
        }

        private boolean c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.e.f
        public void b() {
            CharSequence text;
            CharSequence p;
            super.b();
            TextView textView = (TextView) this.a.get();
            if (c(textView, (InputFilter) this.b.get()) && textView.isAttachedToWindow() && text != (p = e.c().p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(p);
                int selectionEnd = Selection.getSelectionEnd(p);
                textView.setText(p);
                if (p instanceof Spannable) {
                    xj0.b((Spannable) p, selectionStart, selectionEnd);
                }
            }
        }
    }

    xj0(TextView textView) {
        this.m = textView;
    }

    private e.f a() {
        if (this.n == null) {
            this.n = new a(this.m, this);
        }
        return this.n;
    }

    static void b(Spannable spannable, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            Selection.setSelection(spannable, i, i2);
        } else if (i >= 0) {
            Selection.setSelection(spannable, i);
        } else if (i2 >= 0) {
            Selection.setSelection(spannable, i2);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        if (this.m.isInEditMode()) {
            return charSequence;
        }
        int e = e.c().e();
        if (e != 0) {
            if (e == 1) {
                if (i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == this.m.getText()) {
                    return charSequence;
                }
                if (charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return e.c().q(charSequence, 0, charSequence.length());
            }
            if (e != 3) {
                return charSequence;
            }
        }
        e.c().t(a());
        return charSequence;
    }
}
