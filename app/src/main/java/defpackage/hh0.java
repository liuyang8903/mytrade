package defpackage;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hh0 {
    private final b a;
    private int b = Integer.MAX_VALUE;
    private int c = 0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a extends b {
        private final EditText a;
        private final oh0 b;

        a(EditText editText, boolean z) {
            this.a = editText;
            oh0 oh0Var = new oh0(editText, z);
            this.b = oh0Var;
            editText.addTextChangedListener(oh0Var);
            editText.setEditableFactory(ih0.getInstance());
        }

        @Override // hh0.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof lh0) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new lh0(keyListener);
        }

        @Override // hh0.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof jh0 ? inputConnection : new jh0(this.a, inputConnection, editorInfo);
        }

        @Override // hh0.b
        void c(boolean z) {
            this.b.c(z);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z);
    }

    public hh0(EditText editText, boolean z) {
        ow1.h(editText, "editText cannot be null");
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
