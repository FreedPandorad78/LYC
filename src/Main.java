//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
 SingleLinkedList<String> list=new SingleLinkedList<>();
 list.createSingleLinkedList("Hola");
 list.insert( "Jara", 1);
 list.insert("Sin Nombre",  2);
list.show();
list.clear();
list.show();
}
