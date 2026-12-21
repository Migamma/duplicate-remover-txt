# duplicate-remover-txt

Утилита для удаления повторов в текстовых файлах

## Требования
- Java 21
- Maven 3.9+

## Сборка и запуск проекта

Сборка проекта: 
```bash
mvn clean package
```

Точкой входа является класс `org.example.Main`. 

Для запуска утилиты нужно использовать:
```bash
./run.sh <source.txt> <out.txt>
```

## Пример работы

При запуске и тесте на файле: 
```text
parser paerweh wejfgsjg
asw;gjhlk
jasdjhgoirg
jasdjhgoirg
lkgjweroiugtier
\sgvlkdfnb
jasdjhgoirg
jasdjhgoirg
oifjuweqroigfjer
```

Вывод будет таким:
```text
Данные: 
parser
paerweh
wejfgsjg
asw;gjhlk
jasdjhgoirg
jasdjhgoirg
lkgjweroiugtier
\sgvlkdfnb
jasdjhgoirg
jasdjhgoirg
oifjuweqroigfjer
======================================
Значения файла: 
parser
paerweh
wejfgsjg
asw;gjhlk
jasdjhgoirg
lkgjweroiugtier
\sgvlkdfnb
oifjuweqroigfjer

```

А выходной файл будет таким:
```text
parser
paerweh
wejfgsjg
asw;gjhlk
jasdjhgoirg
lkgjweroiugtier
\sgvlkdfnb
oifjuweqroigfjer
```