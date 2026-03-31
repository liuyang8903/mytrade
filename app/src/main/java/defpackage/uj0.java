package defpackage;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class uj0 {
    private final b a;
    private int b = Integer.MAX_VALUE;
    private int c = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a extends b {
        private final EditText a;
        private final bk0 b;

        a(EditText editText, boolean z) {
            this.a = editText;
            bk0 bk0Var = new bk0(editText, z);
            this.b = bk0Var;
            editText.addTextChangedListener(bk0Var);
            editText.setEditableFactory(vj0.getInstance());
        }

        @Override // uj0.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof yj0) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new yj0(keyListener);
        }

        @Override // uj0.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof wj0 ? inputConnection : new wj0(this.a, inputConnection, editorInfo);
        }

        @Override // uj0.b
        void c(boolean z) {
            this.b.c(z);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z);
    }

    public uj0(EditText editText, boolean z) {
        b52.h(editText, "editText cannot be null");
        this.a = new a(editText, z);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.a.b(inputConnection, editorInfo);
    }

    public void c(boolean z) {
        this.a.c(z);
    }
}
