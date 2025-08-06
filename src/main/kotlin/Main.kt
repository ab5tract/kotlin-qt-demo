package org.smxlxms

import io.qt.widgets.*

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    QApplication.initialize(arrayOf());
    QMessageBox.information(null, "QtJambi", "Hello World!");
    QApplication.shutdown();
}