import 'dart:convert';
import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;

const api = 'http://10.0.2.2:8080/api/lessons'; // émulateur Android

void main() => runApp(const MaterialApp(title: 'EduDrive', home: Lessons()));

class Lessons extends StatefulWidget {
  const Lessons({super.key});
  @override
  State<Lessons> createState() => _LessonsState();
}

class _LessonsState extends State<Lessons> {
  List items = [];
  bool loading = true;

  @override
  void initState() {
    super.initState();
    run();
  }

  Future<void> run([Future<http.Response> Function()? action]) async {
    setState(() => loading = true);
    try {
      if (action != null) check(await action());
      final r = check(await http.get(Uri.parse('$api?studentId=1')));
      items = jsonDecode(utf8.decode(r.bodyBytes));
    } catch (e) {
      if (mounted) {
        ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text('$e')));
      }
    }
    if (mounted) setState(() => loading = false);
  }

  http.Response check(http.Response r) {
    if (r.statusCode >= 400) throw jsonDecode(utf8.decode(r.bodyBytes))['message'] ?? 'Erreur';
    return r;
  }

  Future<void> book() async {
    final first = DateTime.now().add(const Duration(days: 3));
    final d = await showDatePicker(
        context: context, initialDate: first, firstDate: first,
        lastDate: first.add(const Duration(days: 60)));
    if (d == null || !mounted) return;
    final t = await showTimePicker(context: context, initialTime: const TimeOfDay(hour: 9, minute: 0));
    if (t == null) return;
    final start = DateTime(d.year, d.month, d.day, t.hour, t.minute);
    await run(() => http.post(Uri.parse(api),
        headers: {'Content-Type': 'application/json'},
        body: jsonEncode({
          'studentId': 1, 'instructorId': 2, 'vehicleId': 3,
          'startsAt': start.toIso8601String(), 'minutes': 60
        })));
  }

  @override
  Widget build(BuildContext context) => Scaffold(
        appBar: AppBar(title: const Text('Mes leçons')),
        body: loading
            ? const Center(child: CircularProgressIndicator())
            : ListView(children: [
                for (final l in items)
                  ListTile(
                    title: Text(l['startsAt'].toString().replaceFirst('T', ' ')),
                    subtitle: Text(l['status']),
                    trailing: l['status'] == 'PLANIFIEE'
                        ? IconButton(
                            tooltip: 'Annuler',
                            icon: const Icon(Icons.close),
                            onPressed: () => run(() => http.post(Uri.parse('$api/${l['id']}/cancel'))))
                        : null,
                  )
              ]),
        floatingActionButton: FloatingActionButton(onPressed: book, child: const Icon(Icons.add)),
      );
}
